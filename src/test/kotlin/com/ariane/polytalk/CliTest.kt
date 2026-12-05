package com.ariane.polytalk

import java.util.Locale
import kotlin.test.Test
import kotlin.test.assertContains
import kotlin.test.assertEquals
import kotlin.test.assertFalse

class CliTest {
    @Test
    fun initialMenuIsMultilingualAndChoiceChangesOutput() {
        val output = simulate("2")
        assertContains(output, "Select language / Selecione o idioma / Seleccione el idioma")
        assertContains(output, "1 - Português")
        assertContains(output, "2 - English")
        assertContains(output, "3 - Español")
        assertContains(output, "Welcome to PolyTalk!")
        assertFalse(output.contains("Opção inválida"))
    }

    @Test
    fun invalidEmptyAndEofInputsExplainThePortugueseFallback() {
        for (input in listOf("x", "", null)) {
            val output = simulate(input)
            assertContains(output, "Opção inválida. Usando Português como padrão.")
            assertContains(output, "Bem-vindo ao PolyTalk!")
        }
    }

    @Test
    fun machineLocaleDoesNotAffectFallbackAndCliDoesNotChangeIt() {
        val previous = Locale.getDefault()
        val display = Locale.getDefault(Locale.Category.DISPLAY)
        val format = Locale.getDefault(Locale.Category.FORMAT)
        try {
            for (machineLocale in listOf(Locale.US, Locale.of("es", "ES"))) {
                Locale.setDefault(machineLocale)
                assertEquals(Language.PORTUGUESE.locale, Messages.forLocale(Locale.JAPAN).locale)
                assertEquals(Locale.ROOT, Messages.root().locale)
                assertContains(simulate(null), "Bem-vindo ao PolyTalk!")
                assertContains(simulate("3"), "¡Bienvenida a PolyTalk!")
                assertEquals(machineLocale, Locale.getDefault())
                assertEquals(machineLocale, Locale.getDefault(Locale.Category.DISPLAY))
                assertEquals(machineLocale, Locale.getDefault(Locale.Category.FORMAT))
            }
        } finally {
            Locale.setDefault(previous)
            Locale.setDefault(Locale.Category.DISPLAY, display)
            Locale.setDefault(Locale.Category.FORMAT, format)
        }
    }

    private fun simulate(input: String?): String =
        buildString { runCli({ input }) { append(it) } }
}
