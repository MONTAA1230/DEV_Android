package com.example.gamer

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import com.example.gamer.ui.*
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            // Utilise automatiquement le thème du système
            val isDarkMode = isSystemInDarkTheme()

            GamerTheme(darkTheme = isDarkMode) {
                val snackbarHostState = remember { SnackbarHostState() }
                val scope = rememberCoroutineScope()

                var currentScreen by remember { mutableStateOf("login") }
                var userEmail by remember { mutableStateOf("") }

                Scaffold(
                    snackbarHost = { SnackbarHost(snackbarHostState) }
                ) { padding ->
                    when (currentScreen) {
                        "login" -> LoginScreen(
                            onNavigateToSignup = {
                                currentScreen = "signup"
                            },
                            onNavigateToForgotPassword = {
                                currentScreen = "forgot_password"
                            },
                            onNavigateToHome = {
                                val intent = android.content.Intent(this@MainActivity, HomeActivity::class.java)
                                startActivity(intent)
                                finish()
                            },
                            showSnack = { msg ->
                                scope.launch {
                                    snackbarHostState.showSnackbar(msg)
                                }
                            },
                            modifier = Modifier.padding(padding)
                        )

                        "signup" -> SignupScreen(
                            onNavigateBack = {
                                currentScreen = "login"
                            },
                            showSnack = { msg ->
                                scope.launch {
                                    snackbarHostState.showSnackbar(msg)
                                }
                            },
                            modifier = Modifier.padding(padding)
                        )

                        "forgot_password" -> ForgotPasswordScreen(
                            onNavigateBack = {
                                currentScreen = "login"
                            },
                            onNavigateToOtp = { email ->
                                userEmail = email
                                currentScreen = "otp"
                            },
                            showSnack = { msg ->
                                scope.launch {
                                    snackbarHostState.showSnackbar(msg)
                                }
                            },
                            modifier = Modifier.padding(padding)
                        )

                        "otp" -> OtpValidationScreen(
                            email = userEmail,
                            onNavigateBack = {
                                currentScreen = "forgot_password"
                            },
                            onNavigateToReset = {
                                currentScreen = "reset_password"
                            },
                            showSnack = { msg ->
                                scope.launch {
                                    snackbarHostState.showSnackbar(msg)
                                }
                            },
                            modifier = Modifier.padding(padding)
                        )

                        "reset_password" -> ResetPasswordScreen(
                            onNavigateBack = {
                                currentScreen = "otp"
                            },
                            onPasswordReset = {
                                currentScreen = "login"
                            },
                            showSnack = { msg ->
                                scope.launch {
                                    snackbarHostState.showSnackbar(msg)
                                }
                            },
                            modifier = Modifier.padding(padding)
                        )
                    }
                }
            }
        }
    }
}