package com.example.codeofthemistery

import com.example.codeofthemistery.data.local.seed.AppSeedData
import com.example.codeofthemistery.domain.evaluator.MiniPythonEvaluator
import com.example.codeofthemistery.domain.model.AlignmentChoice
import com.example.codeofthemistery.domain.model.SceneStep
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class Chapter6And7ScriptTest {

    private val evaluator = MiniPythonEvaluator()

    @Test
    fun `chapters 6 and 7 are marked playable in catalog`() {
        val ch6 = AppSeedData.chaptersMeta.first { it.id == 6 }
        val ch7 = AppSeedData.chaptersMeta.first { it.id == 7 }
        assertTrue(ch6.isPlayable)
        assertTrue(ch7.isPlayable)
    }

    @Test
    fun `chapter 6 script contains 5 acts with unique ids and valid challenge invariants`() {
        assertValidFiveActScript(chapterId = 6)
    }

    @Test
    fun `chapter 7 script contains 5 acts with unique ids and valid challenge invariants`() {
        assertValidFiveActScript(chapterId = 7)
    }

    @Test
    fun `chapter 6 oop boss step rejects starter blanks and passes valid solution`() {
        val script = AppSeedData.getChapterScript(6)
        val bossStep = script.steps.filterIsInstance<SceneStep.CodeBattleStep>().single()

        assertFalse(evaluator.evaluate(bossStep.starterCode, bossStep.validationRule).isRulePassed)

        val solved = bossStep.starterCode
            .replaceFirst("____", "self")
            .replaceFirst("____", "Purifier")
            .replaceFirst("____", "purify")
        val res = evaluator.evaluate(solved, bossStep.validationRule)
        assertTrue(res.errorMessage ?: "ok", res.isRulePassed)
        assertEquals(300, res.variables["dmg"])
        assertEquals(listOf("Purify: 300"), res.stdoutLines)
    }

    @Test
    fun `chapter 7 algorithm boss step rejects starter blanks and passes valid solution`() {
        val script = AppSeedData.getChapterScript(7)
        val bossStep = script.steps.filterIsInstance<SceneStep.CodeBattleStep>().single()

        assertFalse(evaluator.evaluate(bossStep.starterCode, bossStep.validationRule).isRulePassed)

        val solved = bossStep.starterCode
            .replaceFirst("____", ">")
            .replaceFirst("____", "+=")
            .replaceFirst("____", "*")
            .replaceFirst("____", "stabilize")
        val res = evaluator.evaluate(solved, bossStep.validationRule)
        assertTrue(res.errorMessage ?: "ok", res.isRulePassed)
        assertEquals(300, res.variables["kernel_power"])
        assertEquals(listOf("Kernel Power: 300"), res.stdoutLines)
    }

    @Test
    fun `evaluator supports class instantiation inheritance and method calls`() {
        val code = """
            class Base:
                def __init__(self, armor):
                    self.armor = armor
                def boost(self):
                    return self.armor + 20

            class PureShield(Base):
                def double_armor(self):
                    return self.armor * 2

            s = PureShield(50)
            a = s.boost()
            b = s.double_armor()
            print(a, b)
        """.trimIndent()

        val res = evaluator.evaluate(code)
        assertTrue(res.errorMessage ?: "ok", res.isSuccess)
        assertEquals(70, res.variables["a"])
        assertEquals(100, res.variables["b"])
        assertEquals(listOf("70 100"), res.stdoutLines)
    }

    @Test
    fun `evaluator supports attribute augmented assignment and rejects missing self`() {
        val augCode = """
            class Counter:
                def __init__(self, start):
                    self.value = start
                def add(self, delta):
                    self.value += delta
                    return self.value

            c = Counter(10)
            c.add(5)
            c.value *= 2
            final_val = c.value
        """.trimIndent()
        val augRes = evaluator.evaluate(augCode)
        assertTrue(augRes.errorMessage ?: "ok", augRes.isSuccess)
        assertEquals(30, augRes.variables["final_val"])

        val missingSelfCode = """
            class Sentinel:
                def roar():
                    print("ROAR")

            s = Sentinel()
            s.roar()
        """.trimIndent()
        val errRes = evaluator.evaluate(missingSelfCode)
        assertFalse(errRes.isSuccess)
        assertTrue(errRes.errorMessage?.contains("TypeError") == true)
    }

    private fun assertValidFiveActScript(chapterId: Int) {
        val script = AppSeedData.getChapterScript(chapterId)
        assertEquals(chapterId, script.chapterId)

        val ids = script.steps.map { it.id }
        assertEquals("Step IDs must be unique", ids.size, ids.toSet().size)

        val branches = script.steps.filterIsInstance<SceneStep.BranchChoiceStep>()
        assertEquals(1, branches.size)
        assertTrue(branches.first().options.any { it.alignment == AlignmentChoice.PATCH && it.unlockClue != null })
        assertTrue(branches.first().options.any { it.alignment == AlignmentChoice.PURGE && it.bonusForce > 0 })

        val bugHunts = script.steps.filterIsInstance<SceneStep.BugHuntStep>()
        assertEquals(1, bugHunts.size)
        assertTrue(bugHunts.first().bugLineIndex in bugHunts.first().codeLines.indices)

        val chipSteps = script.steps.filterIsInstance<SceneStep.CodeChipsStep>()
        assertEquals(1, chipSteps.size)
        assertEquals(
            chipSteps.first().templateSegments.size - 1,
            chipSteps.first().expectedChipsInOrder.size
        )

        val quizzes = script.steps.filterIsInstance<SceneStep.QuizBattleStep>()
        assertEquals(1, quizzes.size)
        assertTrue(quizzes.first().correctIndex in quizzes.first().options.indices)

        val loots = script.steps.filterIsInstance<SceneStep.LootClaimStep>()
        assertEquals(1, loots.size)
    }
}
