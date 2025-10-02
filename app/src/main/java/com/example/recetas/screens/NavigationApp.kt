package com.example.recetas.screens

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.rememberNavController
import androidx.navigation.compose.composable
import com.example.recetas.viewmodel.RecetaViewModel

@Composable
fun NavigationApp() {
    val navController = rememberNavController()
    val vm: RecetaViewModel = viewModel()

    NavHost(
        navController = navController,
        startDestination = NavScreens.SPLASH.name
    ) {
        composable(NavScreens.SPLASH.name) {
            SplashScreen(navController)
        }
        composable(NavScreens.HOME.name) {
            HomeScreen(navController, vm)
        }
        composable(NavScreens.DETAIL.name) {
            DetailScreen(navController, vm)
        }
        composable(NavScreens.FORM.name) {
            FormScreen(navController, vm)
        }
        composable(NavScreens.RECETA_COMPLETA.name) {
            vm.recetaSeleccionada.value?.let { receta ->
                RecetaCompletaScreen(
                    navController = navController,
                    nombre = receta.nombre,
                    ingredientes = receta.ingredientes,
                    preparacion = receta.preparacion
                )
            }
        }
    }
}