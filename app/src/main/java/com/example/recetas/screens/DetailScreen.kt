package com.example.recetas.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.recetas.viewmodel.RecetaViewModel
import com.example.recetas.model.Receta
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.rememberNavController

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetailScreen(
    navController: NavController,
    vm: RecetaViewModel = viewModel()
) {
    Scaffold(
        topBar = {
            TopAppBar(title = { Text("Recetas encontradas") })
        }
    ) { innerPadding ->
        Column(modifier = Modifier
            .padding(innerPadding)
            .padding(16.dp)) {

            if (vm.recetasEncontradas.isEmpty()) {
                Text("No se encontró ninguna receta con esos ingredientes.")
                Spacer(modifier = Modifier.height(16.dp))
                Button(onClick = {
                    navController.navigate(NavScreens.FORM.name)
                }) {
                    Text("Agregar receta")
                }
            } else {
                vm.recetasEncontradas.forEach { receta ->
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 4.dp)
                            .clickable {
                                vm.recetaSeleccionada.value = receta
                                navController.navigate(NavScreens.RECETA_COMPLETA.name)
                            }
                    ) {
                        Column(modifier = Modifier.padding(8.dp)) {
                            Text("🍽️ ${receta.nombre}", style = MaterialTheme.typography.titleMedium)
                            Text("Toque para ver detalles", style = MaterialTheme.typography.bodySmall)
                        }
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun DetailScreenPreview() {
    val navController = rememberNavController()

    val fakeVM = object : RecetaViewModel() {
        init {
            recetasEncontradas.addAll(
                listOf(
                    Receta(
                        nombre = "Majadito",
                        ingredientes = listOf("Arroz", "Pollo", "Plátano", "Huevo"),
                        preparacion = "Cocer el arroz, freír el plátano y el huevo, mezclar con pollo desmenuzado."
                    ),
                    Receta(
                        nombre = "Arroz a la valenciana",
                        ingredientes = listOf("Arroz", "Tomate", "Ajo", "Pollo"),
                        preparacion = "Preparar el arroz con pollo, tomate y ajo sofrito."
                    )
                )
            )
        }
    }

    DetailScreen(navController = navController, vm = fakeVM)
}