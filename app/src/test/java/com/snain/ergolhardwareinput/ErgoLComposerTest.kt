package com.snain.ergolhardwareinput

import org.junit.Assert.*
import org.junit.Test

class ErgoLComposerTest {
    @Test fun universalDeadKey() {
        val composer = ErgoLComposer()
        for ((input, expected) in mapOf("s" to "é", "e" to "è", "a" to "à",
            "n" to "ê", "c" to "ç", "o" to "œ", "S" to "É", "b" to "—")) {
            assertNull(composer.accept("**", true))
            assertEquals(expected, composer.accept(input, false))
        }
    }

    @Test fun nestedDeadKeys() {
        val composer = ErgoLComposer()
        assertNull(composer.accept("**", true))
        assertNull(composer.accept("**", true))
        assertEquals("ë", composer.accept("e", false))
        assertNull(composer.accept("**", true))
        assertNull(composer.accept("g", false))
        assertEquals("α", composer.accept("a", false))
    }

    @Test fun unknownCompositionKeepsPrintableInput() {
        val composer = ErgoLComposer()
        assertNull(composer.accept("**", true))
        assertEquals("h", composer.accept("h", false))
        assertEquals("a", composer.accept("a", false))
    }

    @Test fun cancelAndReset() {
        val composer = ErgoLComposer()
        assertNull(composer.accept("**", true))
        assertTrue(composer.cancel())
        assertFalse(composer.cancel())
        assertEquals("s", composer.accept("s", false))
        assertNull(composer.accept("**", true))
        composer.reset()
        assertEquals("s", composer.accept("s", false))
    }

    @Test fun normalSymbolsAndNewDeadKey() {
        val composer = ErgoLComposer()
        assertEquals("*", composer.accept("*", false))
        assertNull(composer.accept("**", true))
        assertNull(composer.accept("*^", true))
        assertEquals("â", composer.accept("a", false))
    }

    @Test fun physicalLayout() {
        assertEquals("c" to false, ErgoLKeymap.resolve(android.view.KeyEvent.KEYCODE_W, false, false))
        assertEquals("**" to true, ErgoLKeymap.resolve(android.view.KeyEvent.KEYCODE_O, false, false))
        assertEquals("!" to false, ErgoLKeymap.resolve(android.view.KeyEvent.KEYCODE_O, true, false))
        assertEquals("*^" to true, ErgoLKeymap.resolve(android.view.KeyEvent.KEYCODE_Q, true, true))
        assertEquals("*" to false, ErgoLKeymap.resolve(android.view.KeyEvent.KEYCODE_I, false, true))
    }
}
