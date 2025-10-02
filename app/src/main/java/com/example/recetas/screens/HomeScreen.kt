package com.example.recetas.screens

import android.annotation.SuppressLint
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.recetas.viewmodel.RecetaViewModel
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.rememberNavController

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    navController: NavController,
    vm: RecetaViewModel = viewModel()
) {
    Scaffold(
        topBar = {
            TopAppBar(title = { Text("Selecciona ingredientes") })
        }
    ) { innerPadding ->
        Column(modifier = Modifier
            .padding(innerPadding)
            .padding(16.dp)) {

            Text("Ingredientes disponibles:")
            Spacer(modifier = Modifier.height(8.dp))

            vm.ingredientesDisponibles.forEach { ingrediente ->
                val seleccionado = ingrediente in vm.ingredientesSeleccionados
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable {
                            if (seleccionado) {
                                vm.ingredientesSeleccionados.remove(ingrediente)
                            } else {
                                vm.ingredientesSeleccionados.add(ingrediente)
                            }
                        }
                        .padding(vertical = 4.dp),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(ingrediente)
                    if (seleccionado) {
                        Text("✔", color = MaterialTheme.colorScheme.primary)
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            Button(
                onClick = {
                    vm.buscarRecetas()
                    navController.navigate(NavScreens.DETAIL.name)
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Buscar receta")
            }
        }
    }
}

@SuppressLint("ViewModelConstructorInComposable")
@Preview(showBackground = true)
@Composable
fun HomeScreenPreview() {
    val navController = rememberNavController()
    val vm = RecetaViewModel()

    vm.ingredientesSeleccionados.add("Arroz")
    vm.ingredientesSeleccionados.add("Pollo")

    HomeScreen(navController = navController, vm = vm)
}