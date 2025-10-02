package com.example.recetas.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.recetas.R
import kotlinx.coroutines.delay

@Composable
fun SplashScreen(navController: NavController = rememberNavController()) {
    Image(
        painter = painterResource(id = R.drawable.splash2),
        contentDescription = "Pantalla de bienvenida",
        modifier = Modifier.fillMaxSize()
    )

    LaunchedEffect(Unit) {
        delay(3000)
        navController.navigate(NavScreens.HOME.name) {
            popUpTo(NavScreens.SPLASH.name) { inclusive = true }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun SplashScreenPreview() {
    SplashScreen()
}