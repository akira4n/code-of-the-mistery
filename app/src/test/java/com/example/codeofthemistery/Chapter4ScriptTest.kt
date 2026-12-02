package com.example.codeofthemistery

import com.example.codeofthemistery.data.local.seed.AppSeedData
import com.example.codeofthemistery.domain.evaluator.MiniPythonEvaluator
import com.example.codeofthemistery.domain.model.AlignmentChoice
import com.example.codeofthemistery.domain.model.BackgroundKey
import com.example.codeofthemistery.domain.model.EnemyType
import com.example.codeofthemistery.domain.model.SceneStep
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test

class Chapter4ScriptTest {

    private val evaluator = MiniPythonEvaluator()

    @Test
    fun `chapter 4 script is playable and contains all 5 acts with valid challenge invariants`() {
        val meta = AppSeedData.chaptersMeta.find { it.id == 4 }
        assertNotNull(meta)
        assertTrue("Chapter 4 must be marked playable", meta!!.isPlayable)

        val script = AppSeedData.getChapterScript(4)
        assertEquals(4, script.chapterId)
        assertEquals(1000, script.rewardXp)
        assertEquals(1500, script.rewardPoints)
        assertTrue("Cliffhanger text must be present", script.cliffhangerText.isNotBlank())

        val ids = script.steps.map { it.id }
        assertEquals("Step IDs must be unique", ids.size, ids.toSet().size)
        assertTrue(
            "All Chapter 4 steps should use MEMORY_VAULT background",
            script.steps.all { it.backgroundKey == BackgroundKey.MEMORY_VAULT }
        )

        val branches = script.steps.filterIsInstance<SceneStep.BranchChoiceStep>()
        assertEquals(1, branches.size)
        val patchOption = branches.first().options.find { it.alignment == AlignmentChoice.PATCH }
        assertNotNull(patchOption)
        assertNotNull(patchOption!!.unlockClue)
        assertTrue(patchOption.weakensBoss)
        assertEquals("item_syntax_potion", patchOption.bonusItemId)
        assertEquals(1, patchOption.bonusItemQuantity)

        val purgeOption = branches.first().options.find { it.alignment == AlignmentChoice.PURGE }
        assertNotNull(purgeOption)
        assertEquals(30, purgeOption!!.bonusForce)
        assertFalse(purgeOption.weakensBoss)

        val bugHunts = script.steps.filterIsInstance<SceneStep.BugHuntStep>()
        assertEquals(1, bugHunts.size)
        val mimicBug = bugHunts.first()
        assertEquals(EnemyType.DATA_MIMIC, mimicBug.enemyType)
        assertEquals(100, mimicBug.enemyMaxHp)
        assertEquals(50, mimicBug.damageToEnemy)
        assertEquals(2, mimicBug.bugLineIndex)

        val quizzes = script.steps.filterIsInstance<SceneStep.QuizBattleStep>()
        assertEquals(1, quizzes.size)
        assertEquals(50, quizzes.first().damageToEnemy)
        assertTrue(quizzes.first().correctIndex in quizzes.first().options.indices)
        assertNotNull(quizzes.first().helpMateri)
        assertEquals(100, mimicBug.damageToEnemy + quizzes.first().damageToEnemy)

        val chipSteps = script.steps.filterIsInstance<SceneStep.CodeChipsStep>()
        assertEquals(1, chipSteps.size)
        val bossPhase1 = chipSteps.first()
        assertEquals(EnemyType.CACHE_PHANTOM, bossPhase1.enemyType)
        assertEquals(220, bossPhase1.enemyMaxHp)
        assertEquals(110, bossPhase1.damageToEnemy)
        assertEquals(listOf("meta[\"weak\"]"), bossPhase1.expectedChipsInOrder)

        val codeSteps = script.steps.filterIsInstance<SceneStep.CodeBattleStep>()
        assertEquals(1, codeSteps.size)
        assertEquals(220, bossPhase1.damageToEnemy + codeSteps.first().damageToEnemy)
    }

    @Test
    fun `chapter 4 boss coding step enforces blanks, standard power 200 and overdrive origin_patch 270`() {
        val script = AppSeedData.getChapterScript(4)
        val bossCode = script.steps.filterIsInstance<SceneStep.CodeBattleStep>().single()

        assertFalse(evaluator.evaluate(bossCode.starterCode, bossCode.validationRule).isRulePassed)

        val wrongKeyCode = bossCode.starterCode
            .replaceFirst("____", "nodes")
            .replaceFirst("____", "\"code\"")
        assertFalse(
            "Adding string value from key 'code' must fail with TypeError",
            evaluator.evaluate(wrongKeyCode, bossCode.validationRule).isRulePassed
        )

        val solvedStandard = bossCode.starterCode
            .replaceFirst("____", "nodes")
            .replaceFirst("____", "\"power\"")
        val stdRes = evaluator.evaluate(solvedStandard, bossCode.validationRule)
        assertTrue(stdRes.isRulePassed)
        assertEquals(120, stdRes.variables["total"])
        assertEquals(200, stdRes.variables["final_hit"])
        assertTrue(stdRes.stdoutLines.any { it.contains("Vault Hit: 200") })

        val solvedOverdrive = bossCode.starterCode
            .replaceFirst("____", "nodes")
            .replaceFirst("____", "\"origin_patch\"")
        val odRes = evaluator.evaluate(solvedOverdrive, bossCode.validationRule)
        assertTrue(odRes.isRulePassed)
        assertEquals(120, odRes.variables["total"])
        assertEquals(270, odRes.variables["final_hit"])
        assertTrue(odRes.stdoutLines.any { it.contains("Vault Hit: 270") })
    }
}
