package com.example.project.ui.auth

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = "login") {
        composable("login") {
            LoginScreen(
                onLoginClick = { /* TODO: Handle login */ },
                onSignUpClick = { navController.navigate("signup") },
                onForgotPasswordClick = { /* TODO: Handle forgot password */ }
            )
        }
        composable("signup") {
            SignUpScreen(
                onSignUpClick = { /* TODO: Handle sign up */ },
                onLoginClick = { navController.navigate("login") }
            )
        }
    }
}
