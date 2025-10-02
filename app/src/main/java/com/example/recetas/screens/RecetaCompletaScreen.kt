package com.example.recetas.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.rememberNavController

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RecetaCompletaScreen(
    navController: NavController,
    nombre: String,
    ingredientes: List<String>,
    preparacion: String
) {
    Scaffold(
        topBar = {
            TopAppBar(title = { Text(nombre) })
        }
    ) { innerPadding ->
        Column(modifier = Modifier
            .padding(innerPadding)
            .padding(16.dp)) {

            Text("Ingredientes:", style = MaterialTheme.typography.titleMedium)
            ingredientes.forEachIndexed { index, ingrediente ->
                Text("${index + 1}. $ingrediente")
            }

            Spacer(modifier = Modifier.height(16.dp))

            Text("Preparación:", style = MaterialTheme.typography.titleMedium)
            Text(preparacion)

            Spacer(modifier = Modifier.height(16.dp))

            Button(onClick = { navController.popBackStack() }) {
                Text("Volver")
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun RecetaCompletaScreenPreview() {
    val navController = rememberNavController()

    val nombre = "Majadito"
    val ingredientes = listOf("Arroz", "Pollo", "Plátano", "Huevo")
    val preparacion = "Cocer el arroz, freír el plátano y el huevo, mezclar con pollo desmenuzado."

    RecetaCompletaScreen(
        navController = navController,
        nombre = nombre,
        ingredientes = ingredientes,
        preparacion = preparacion
    )
}