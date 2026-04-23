package com.villa.camarataller.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.*
import com.villa.camarataller.ui.screens.CameraScreen
import com.villa.camarataller.ui.screens.HomeScreen

@Composable
fun NavGraph() {

    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "home"
    ) {

        composable("home") {
            HomeScreen(navController)
        }

        composable("camera") {
            CameraScreen()
        }
    }
}