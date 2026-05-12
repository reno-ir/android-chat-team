package com.example.chatreno.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.chatreno.ui.screens.chat.ChatScreen
import com.example.chatreno.ui.screens.login.LoginScreen

@Composable
fun AppNavigation() {

    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "login"
    ) {

        composable("login") {
            LoginScreen()
        }

        composable("chat") {
            ChatScreen()
        }
    }
}