package com.ariane.polytalk

import java.util.Locale
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNull

class LanguageTest {
    @Test fun selectsPortuguese() = assertEquals(Language.PORTUGUESE, Language.fromInput("1"))
    @Test fun selectsEnglish() = assertEquals(Language.ENGLISH, Language.fromInput("2"))
    @Test fun selectsSpanish() = assertEquals(Language.SPANISH, Language.fromInput("3"))
    @Test fun rejectsInvalidInput() = assertNull(Language.fromInput("x"))
    @Test fun rejectsEmptyInput() = assertNull(Language.fromInput(""))
    @Test fun rejectsEof() = assertNull(Language.fromInput(null))
    @Test fun trimsSpaces() = assertEquals(Language.SPANISH, Language.fromInput(" 3 "))
    @Test fun unsupportedLocaleUsesPortuguese() =
        assertEquals(Language.PORTUGUESE, Language.fromLocale(Locale.JAPAN))
}
