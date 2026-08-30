package com.example.hello

import org.junit.Assert.assertEquals
import org.junit.Test

class GreetingTest {

    @Test
    fun `message includes the supplied name`() {
        assertEquals("Hello, Ada!", Greeting.message("Ada"))
    }

    @Test
    fun `message trims surrounding whitespace`() {
        assertEquals("Hello, Ada!", Greeting.message("  Ada  "))
    }

    @Test
    fun `message falls back when the name is blank`() {
        assertEquals("Hello, Android!", Greeting.message("   "))
    }

    @Test
    fun `tapLabel reads naturally for zero, one and many taps`() {
        assertEquals("No taps yet", Greeting.tapLabel(0))
        assertEquals("1 tap", Greeting.tapLabel(1))
        assertEquals("7 taps", Greeting.tapLabel(7))
    }
}
