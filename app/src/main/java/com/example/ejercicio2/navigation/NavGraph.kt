package com.example.ejercicio2.navigation

import androidx.compose.runtime.*
import androidx.navigation.compose.*
import com.example.myapp.ui.auth.*
import com.example.myapp.ui.home.*

@Composable
fun NavGraph(viewModel: AuthViewModel) {
    val navController = rememberNavController()
    val isLoggedIn by viewModel.isLoggedIn.collectAsState()

    // Si isLoggedIn es null, podrías mostrar una pantalla de carga aquí
    if (isLoggedIn == null) return

    val startRoute = if (isLoggedIn == true) "home" else "login"

    NavHost(navController = navController, startDestination = startRoute) {
        composable("login") {
            LoginScreen(viewModel)
            // Si el estado cambia a logueado, saltamos a Home
            if (isLoggedIn == true) {
                LaunchedEffect(Unit) {
                    navController.navigate("home") { popUpTo("login") { inclusive = true } }
                }
            }
        }
        composable("home") {
            HomeScreen(viewModel)
            // Si el estado cambia a deslogueado, volvemos a Login
            if (isLoggedIn == false) {
                LaunchedEffect(Unit) {
                    navController.navigate("login") { popUpTo("home") { inclusive = true } }
                }
            }
        }
    }
}