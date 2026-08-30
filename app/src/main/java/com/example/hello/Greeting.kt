package com.example.hello

/**
 * Pure presentation logic, kept free of Android types so it can be covered by
 * plain JVM unit tests.
 */
object Greeting {

    /** Formats the greeting shown on the home screen. */
    fun message(name: String): String {
        val trimmed = name.trim()
        return if (trimmed.isEmpty()) "Hello, Android!" else "Hello, $trimmed!"
    }

    /** Formats the tap counter label, pluralised for readability. */
    fun tapLabel(taps: Int): String = when (taps) {
        0 -> "No taps yet"
        1 -> "1 tap"
        else -> "$taps taps"
    }
}
