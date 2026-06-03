package com.example.chatreno.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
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
            LoginScreen(
                onLoginClick = { username ->
                    navController.navigate("chat/$username")
                }
            )
        }

        composable(
            route = "chat/{username}",

                arguments = listOf(
                    navArgument("username"){
                        type = NavType.StringType
                    }
                )
            ) {backStackEntry ->
            val username =
                backStackEntry.arguments?.getString("username") ?: "Usuario"

            ChatScreen(
                username = username
            )
        }
    }
}