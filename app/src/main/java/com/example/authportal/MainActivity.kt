package com.example.authportal

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.authportal.ui.screens.*
import com.example.authportal.ui.theme.AuthPortalTheme

/**
 * Entry activity – sets up Compose + Navigation.
 * Graph: Splash -> AuthChoice -> Register -> (back) -> Login -> Home
 */
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            AuthPortalTheme {
                Surface(color = MaterialTheme.colorScheme.background) {
                    val nav = rememberNavController()
                    NavHost(navController = nav, startDestination = "splash") {
                        composable("splash") {
                            SplashScreen(onDone = {
                                nav.navigate("auth") { popUpTo("splash") { inclusive = true } }
                            })
                        }
                        composable("auth") {
                            AuthChoiceScreen(
                                onLogin = { nav.navigate("login") },
                                onRegister = { nav.navigate("register") }
                            )
                        }
                        composable("register") {
                            RegisterScreen(onRegistered = { nav.popBackStack() })
                        }
                        composable("login") {
                            LoginScreen(onSuccess = {
                                nav.navigate("home") { popUpTo("auth") { inclusive = true } }
                            })
                        }
                        composable("home") {
                            HomeScreen(onLogout = {
                                nav.navigate("auth") { popUpTo(0) }
                            })
                        }
                    }
                }
            }
        }
    }
}
