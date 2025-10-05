package com.example.authportal.ui.screens

import android.content.Intent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp

/**
 * Simple post-login screen with a Logout and Share intent.
 */
@Composable
fun HomeScreen(onLogout: () -> Unit) {
    val ctx = LocalContext.current

    Column(
        Modifier.fillMaxSize().padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text("You’re in 🎉")
        Spacer(Modifier.height(8.dp))
        Text("This is your AuthPortal home screen.")
        Spacer(Modifier.height(16.dp))

        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            OutlinedButton(onClick = onLogout) { Text("Log out") }
            OutlinedButton(onClick = {
                val share = Intent(Intent.ACTION_SEND).apply {
                    type = "text/plain"
                    putExtra(Intent.EXTRA_TEXT, "I built an Auth app with Jetpack Compose! #AuthPortal")
                }
                ctx.startActivity(Intent.createChooser(share, "Share AuthPortal"))
            }) { Text("Share app") }
        }
    }
}
