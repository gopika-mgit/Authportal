package com.example.authportal.ui.screens

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp

/**
 * Landing screen: choose Login or Register.
 * Includes a mailto: intent to demonstrate Android intents.
 */
@Composable
fun AuthChoiceScreen(onLogin: () -> Unit, onRegister: () -> Unit) {
    val ctx = LocalContext.current
    val supportEmail = Intent(Intent.ACTION_SENDTO, Uri.parse("mailto:")).apply {
        putExtra(Intent.EXTRA_SUBJECT, "AuthPortal – Support")
        putExtra(Intent.EXTRA_TEXT, "Hi, I need help with AuthPortal.")
    }

    Box(Modifier.fillMaxSize().padding(24.dp)) {
        Column(
            Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text("Welcome", style = MaterialTheme.typography.headlineLarge)
            Spacer(Modifier.height(24.dp))
            Button(onClick = onLogin, modifier = Modifier.fillMaxWidth(0.6f)) { Text("Log In") }
            Spacer(Modifier.height(12.dp))
            OutlinedButton(onClick = onRegister, modifier = Modifier.fillMaxWidth(0.6f)) { Text("Register") }
            Spacer(Modifier.height(24.dp))
            TextButton(onClick = { ctx.startActivity(supportEmail) }) { Text("Need help? Contact support") }
        }
    }
}
