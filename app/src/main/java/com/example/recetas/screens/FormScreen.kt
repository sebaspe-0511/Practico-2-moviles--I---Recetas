package com.example.recetas.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.recetas.viewmodel.RecetaViewModel
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.rememberNavController

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FormScreen(
    navController: NavController,
    vm: RecetaViewModel = viewModel()
) {
    var ingredienteNuevo by remember { mutableStateOf("") }

    Scaffold(
        topBar = {
            TopAppBar(title = { Text("Agregar receta") })
        }
    ) { innerPadding ->
        Column(modifier = Modifier
            .padding(innerPadding)
            .padding(16.dp)) {

            OutlinedTextField(
                value = vm.recetaNuevaNombre.value,
                onValueChange = { vm.recetaNuevaNombre.value = it },
                label = { Text("Nombre de la receta") },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(8.dp))

            OutlinedTextField(
                value = ingredienteNuevo,
                onValueChange = { ingredienteNuevo = it },
                label = { Text("Ingrediente") },
                modifier = Modifier.fillMaxWidth()
            )

            Button(
                onClick = {
                    val limpio = ingredienteNuevo.trim()
                    if (limpio.isNotEmpty() && limpio !in vm.recetaNuevaIngredientes) {
                        vm.recetaNuevaIngredientes.add(limpio)
                        ingredienteNuevo = ""
                    }
                },
                modifier = Modifier.padding(vertical = 8.dp)
            ) {
                Text("Agregar a la lista")
            }

            Text("Ingredientes agregados:")
            vm.recetaNuevaIngredientes.forEachIndexed { index, ingrediente ->
                Text("${index + 1}. $ingrediente")
            }

            Spacer(modifier = Modifier.height(8.dp))

            OutlinedTextField(
                value = vm.recetaNuevaPreparacion.value,
                onValueChange = { vm.recetaNuevaPreparacion.value = it },
                label = { Text("Preparación") },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(16.dp))

            Button(
                onClick = {
                    vm.agregarRecetaNueva()
                    navController.popBackStack()
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Guardar receta")
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun FormScreenPreview() {
    val navController = rememberNavController()

    val fakeVM = object : RecetaViewModel() {
        init {
            recetaNuevaNombre.value = "Majadito"
            recetaNuevaIngredientes.addAll(listOf("Arroz", "Pollo", "Plátano", "Huevo"))
            recetaNuevaPreparacion.value = "Cocer el arroz, freír el plátano y el huevo, mezclar con pollo desmenuzado."
        }
    }

    FormScreen(navController = navController, vm = fakeVM)
}