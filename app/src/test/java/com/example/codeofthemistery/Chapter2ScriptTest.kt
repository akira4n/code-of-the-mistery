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

class Chapter2ScriptTest {

    private val evaluator = MiniPythonEvaluator()

    @Test
    fun `chapter 2 script contains all 5 acts with unique ids and valid challenge invariants`() {
        val script = AppSeedData.getChapterScript(2)
        assertEquals(2, script.chapterId)
        assertEquals(650, script.rewardXp)
        assertEquals(800, script.rewardPoints)
        assertTrue("Cliffhanger text must be present", script.cliffhangerText.isNotBlank())

        val ids = script.steps.map { it.id }
        assertEquals("Step IDs must be unique", ids.size, ids.toSet().size)
        assertTrue(
            "All Chapter 2 steps should use SUBWAY_FIREWALL background",
            script.steps.all { it.backgroundKey == BackgroundKey.SUBWAY_FIREWALL }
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
        assertEquals(20, purgeOption!!.bonusForce)
        assertFalse(purgeOption.weakensBoss)

        val bugHunts = script.steps.filterIsInstance<SceneStep.BugHuntStep>()
        assertEquals(1, bugHunts.size)
        val turretBug = bugHunts.first()
        assertEquals(EnemyType.TURRET, turretBug.enemyType)
        assertEquals(70, turretBug.enemyMaxHp)
        assertEquals(35, turretBug.damageToEnemy)
        assertEquals(2, turretBug.bugLineIndex)
        assertFalse(turretBug.codeLines[2].trim().endsWith(":"))

        val quizzes = script.steps.filterIsInstance<SceneStep.QuizBattleStep>()
        assertEquals(2, quizzes.size)
        assertTrue(quizzes.all { it.correctIndex in it.options.indices && it.helpMateri != null })

        val turretDamage = turretBug.damageToEnemy + quizzes[0].damageToEnemy
        assertEquals(70, turretDamage)

        val codeSteps = script.steps.filterIsInstance<SceneStep.CodeBattleStep>()
        assertEquals(1, codeSteps.size)
        val bossDamage = quizzes[1].damageToEnemy + codeSteps.first().damageToEnemy
        assertEquals(150, bossDamage)
    }

    @Test
    fun `chapter 2 boss coding step enforces blanks, operator pattern, standard 80 and overdrive 120`() {
        val script = AppSeedData.getChapterScript(2)
        val bossCode = script.steps.filterIsInstance<SceneStep.CodeBattleStep>().single()

        assertFalse(evaluator.evaluate(bossCode.starterCode, bossCode.validationRule).isRulePassed)

        val wrongEquality = bossCode.starterCode
            .replaceFirst("____", "==")
            .replaceFirst("____", "elif")
            .replaceFirst("____", "\"STRIKE\"")
            .replaceFirst("____", "80")
        assertFalse(
            "Distractor '==' should be rejected by requiredPatterns",
            evaluator.evaluate(wrongEquality, bossCode.validationRule).isRulePassed
        )

        val solvedStandard = bossCode.starterCode
            .replaceFirst("____", "<")
            .replaceFirst("____", "elif")
            .replaceFirst("____", "\"STRIKE\"")
            .replaceFirst("____", "80")
        val stdRes = evaluator.evaluate(solvedStandard, bossCode.validationRule)
        assertTrue(stdRes.isRulePassed)
        assertTrue(stdRes.stdoutLines.any { it.contains("STRIKE 80") })

        val solvedOverdrive = bossCode.starterCode
            .replaceFirst("____", "<")
            .replaceFirst("____", "elif")
            .replaceFirst("____", "\"STRIKE\"")
            .replaceFirst("____", "120")
        val odRes = evaluator.evaluate(solvedOverdrive, bossCode.validationRule)
        assertTrue(odRes.isRulePassed)
        assertTrue(odRes.stdoutLines.any { it.contains("STRIKE 120") })

        val solvedLessOrEqual = bossCode.starterCode
            .replaceFirst("____", "<=")
            .replaceFirst("____", "elif")
            .replaceFirst("____", "\"STRIKE\"")
            .replaceFirst("____", "80")
        assertTrue(evaluator.evaluate(solvedLessOrEqual, bossCode.validationRule).isRulePassed)
    }
}
