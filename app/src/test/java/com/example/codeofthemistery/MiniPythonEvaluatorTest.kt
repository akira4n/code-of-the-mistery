package com.example.codeofthemistery

import com.example.codeofthemistery.domain.evaluator.MiniPythonEvaluator
import com.example.codeofthemistery.domain.model.CodeValidationRule
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class MiniPythonEvaluatorTest {

    private val evaluator = MiniPythonEvaluator()

    @Test
    fun `chapter 1 variable assignment and print executes with exit code 0`() {
        val code = """
            # Komentar diabaikan
            nama = "Dokja"
            HP = 6
            skill = "Programming"
            print("Nama:", nama)
            print("HP:", HP)
            print("Skill:", skill)
        """.trimIndent()
        val rule = CodeValidationRule(
            nonEmptyStringVars = listOf("nama", "skill"),
            expectedVars = mapOf("HP" to 6),
            minStdoutLines = 3
        )

        val result = evaluator.evaluate(code, rule)
        assertTrue(result.isSuccess)
        assertTrue(result.isRulePassed)
        assertEquals(0, result.exitCode)
        assertEquals(listOf("Nama: Dokja", "HP: 6", "Skill: Programming"), result.stdoutLines)
    }

    @Test
    fun `chapter 1 condition lowers shields and computes total_power`() {
        val code = """
            energy = 70
            shields_active = True
            if energy > 50:
                shields_active = False
                total_power = 100
            print("Power:", total_power)
        """.trimIndent()
        val rule = CodeValidationRule(
            requiredKeywords = listOf("if"),
            expectedVars = mapOf("shields_active" to false, "total_power" to 100),
            expectedStdoutContains = listOf("Power:", "100")
        )

        val result = evaluator.evaluate(code, rule)
        assertTrue(result.isSuccess)
        assertTrue(result.isRulePassed)
        assertEquals(false, result.variables["shields_active"])
        assertEquals(100, result.variables["total_power"])
    }

    @Test
    fun `chapter 2 if elif else chooses correct branch`() {
        val code = """
            distance = 12
            if distance <= 15:
                mode = "STRIKE"
                damage = 80
            else:
                mode = "SCAN"
                damage = 20
            print(mode, damage)
        """.trimIndent()
        val rule = CodeValidationRule(
            requiredKeywords = listOf("if", "else"),
            expectedVars = mapOf("mode" to "STRIKE", "damage" to 80)
        )

        val result = evaluator.evaluate(code, rule)
        assertTrue(result.isRulePassed)
        assertEquals("STRIKE 80", result.stdoutLines.first())
    }

    @Test
    fun `chapter 3 def function and for loop calculate boss combo damage`() {
        val code = """
            def calc_combo(base):
                return base * 2

            total_power = 0
            for i in range(3):
                total_power += calc_combo(25)

            print("Boss Damage:", total_power)
        """.trimIndent()
        val rule = CodeValidationRule(
            requiredKeywords = listOf("def", "for"),
            expectedVars = mapOf("total_power" to 150),
            expectedStdoutContains = listOf("Boss Damage:", "150")
        )

        val result = evaluator.evaluate(code, rule)
        assertTrue(result.isRulePassed)
        assertEquals(150, result.variables["total_power"])
    }

    @Test
    fun `infinite while loop is safely aborted at max steps`() {
        val code = """
            x = 0
            while True:
                x += 1
        """.trimIndent()

        val result = evaluator.evaluate(code)
        assertFalse(result.isSuccess)
        assertEquals(1, result.exitCode)
        assertTrue(result.errorMessage?.contains("Batas eksekusi") == true)
    }

    @Test
    fun `syntax error missing colon returns informative error`() {
        val code = """
            energy = 70
            if energy > 50
                total_power = 100
        """.trimIndent()

        val result = evaluator.evaluate(code)
        assertFalse(result.isSuccess)
        assertTrue(result.errorMessage?.contains("SyntaxError") == true)
    }

    @Test
    fun `unfilled placeholder token ____ is rejected with clear SyntaxError`() {
        val code = """
            nama = ____
            HP = 6
            print(nama, HP)
        """.trimIndent()
        val rule = CodeValidationRule(
            nonEmptyStringVars = listOf("nama"),
            expectedVars = mapOf("HP" to 6)
        )

        val result = evaluator.evaluate(code, rule)
        assertFalse(result.isSuccess)
        assertFalse(result.isRulePassed)
        assertEquals(1, result.exitCode)
        assertTrue(result.errorMessage?.contains("____") == true)
    }

    @Test
    fun `allowedVarValues accepts standard 100 or overdrive 150 and rejects invalid value`() {
        val rule = CodeValidationRule(
            requiredKeywords = listOf("if"),
            expectedVars = mapOf("shields_active" to false),
            allowedVarValues = mapOf("total_power" to listOf(100, 150)),
            expectedStdoutContains = listOf("Power:")
        )

        val overdriveCode = """
            energy = 70
            shields_active = True
            total_power = 0
            if energy > 50:
                shields_active = False
                total_power = 150
            print("Power:", total_power)
        """.trimIndent()

        val wrongPowerCode = overdriveCode.replace("150", "50")

        assertTrue(evaluator.evaluate(overdriveCode, rule).isRulePassed)
        assertFalse(evaluator.evaluate(wrongPowerCode, rule).isRulePassed)
    }

    @Test
    fun `chapter 4 dictionary literal lookup mutation len in and list append work correctly`() {
        val code = """
            items = ["Key", "Shield"]
            items.append("Potion")
            vault = {"sector": 4, "locked": True}
            vault["locked"] = False
            has_sector = "sector" in vault
            count_items = len(items)
            count_vault = len(vault)
            print(vault["sector"], vault["locked"], items[-1])
        """.trimIndent()

        val result = evaluator.evaluate(code)
        assertTrue(result.isSuccess)
        assertEquals(0, result.exitCode)
        assertEquals(true, result.variables["has_sector"])
        assertEquals(3, result.variables["count_items"])
        assertEquals(2, result.variables["count_vault"])
        assertEquals(listOf("4 False Potion"), result.stdoutLines)
    }

    @Test
    fun `dictionary missing key returns educational KeyError`() {
        val code = """
            meta = {"weak": 2}
            x = meta["missing"]
        """.trimIndent()

        val result = evaluator.evaluate(code)
        assertFalse(result.isSuccess)
        assertTrue(result.errorMessage?.contains("KeyError") == true)
    }
}
