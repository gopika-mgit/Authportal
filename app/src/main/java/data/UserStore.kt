package com.example.authportal.data

import android.content.Context
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

// Single preferences file for the app
private val Context.dataStore by preferencesDataStore("authportal_prefs")

/**
 * Minimal persistence for coursework (stores one user, plaintext).
 */
class UserStore(private val context: Context) {

    // Use type-specific keys
    private object Keys {
        val First = stringPreferencesKey("first")
        val Last  = stringPreferencesKey("last")
        val Dob   = stringPreferencesKey("dob")
        val Email = stringPreferencesKey("email")
        val Pass  = stringPreferencesKey("pass")
    }

    suspend fun saveUser(first: String, last: String, dob: String, email: String, pass: String) {
        context.dataStore.edit { p ->
            p[Keys.First] = first
            p[Keys.Last]  = last
            p[Keys.Dob]   = dob
            p[Keys.Email] = email.lowercase()
            p[Keys.Pass]  = pass
        }
    }

    data class User(val first: String, val last: String, val dob: String, val email: String, val pass: String)

    val userFlow: Flow<User?> = context.dataStore.data.map { p: Preferences ->
        val email = p[Keys.Email] ?: return@map null
        User(
            first = p[Keys.First].orEmpty(),
            last  = p[Keys.Last].orEmpty(),
            dob   = p[Keys.Dob].orEmpty(),
            email = email,
            pass  = p[Keys.Pass].orEmpty()
        )
    }

    fun checkCredentials(email: String, pass: String): Flow<Boolean> =
        userFlow.map { u -> u != null && u.email.equals(email.trim(), true) && u.pass == pass }
}
