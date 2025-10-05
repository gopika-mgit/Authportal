package com.example.authportal.util

import java.text.ParseException
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale

private val EMAIL = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$".toRegex()
private val NAME  = "^[A-Za-z' -]+$".toRegex()

fun validateFirst(s: String): String? =
    when {
        s.isBlank() -> "First name is required"
        !NAME.matches(s) -> "Only letters, spaces, ' and -"
        s.length < 3 -> "At least 3 characters"
        s.length > 30 -> "Max 30 characters"
        else -> null
    }

fun validateLast(s: String): String? =
    when {
        s.isBlank() -> "Family name is required"
        !NAME.matches(s) -> "Only letters, spaces, ' and -"
        s.length < 2 -> "At least 2 characters"
        s.length > 30 -> "Max 30 characters"
        else -> null
    }

fun validateDob(s: String): String? {
    if (s.isBlank()) return "Date of birth is required"
    val fmt = SimpleDateFormat("MM/dd/yyyy", Locale.US).apply { isLenient = false }
    val date = try { fmt.parse(s) } catch (_: ParseException) { return "Use MM/DD/YYYY" }
    val dobCal = Calendar.getInstance().apply { time = date!! }
    val now = Calendar.getInstance()
    var age = now.get(Calendar.YEAR) - dobCal.get(Calendar.YEAR)
    if (now.get(Calendar.DAY_OF_YEAR) < dobCal.get(Calendar.DAY_OF_YEAR)) age--
    return if (age < 13) "You must be at least 13" else null
}

fun validateEmail(s: String): String? =
    when {
        s.isBlank() -> "Email is required"
        !EMAIL.matches(s.trim()) -> "Invalid email format"
        else -> null
    }

fun validatePassword(s: String): String? {
    val strong = s.length >= 8 && s.any { it.isDigit() } && s.any { it.isLetter() }
    return when {
        s.isBlank() -> "Password is required"
        !strong -> "Min 8 chars with letters & a number"
        else -> null
    }
}
