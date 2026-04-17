package com.example.clasesdemenus.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.clasesdemenus.screens.EmailScreen
import com.example.clasesdemenus.screens.FavoritesScreen
import com.example.clasesdemenus.screens.HomeScreen
import com.example.clasesdemenus.screens.ProfileScreen
import com.example.clasesdemenus.screens.UbicationScreen

//@Composable
/*fun AppNavGraph() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "home"
    ) {
        composable("home") {
            HomeScreen(navController)
        }

        composable("profile") {
            ProfileScreen(navController)
        }

        composable("favorites") {
            FavoritesScreen(navController)
        }

        composable("email") {
            EmailScreen(navController)
        }

        composable("ubication") {
            UbicationScreen(navController)
        }
    }
} */