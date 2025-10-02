package com.example.recetas.repository

import com.example.recetas.model.Receta

class RecetaRepository {
    private val recetas = mutableListOf(
        Receta(
            nombre = "Majadito",
            ingredientes = listOf("Huevo", "Pollo", "Plátano", "Arroz"),
            preparacion = "Cocer el arroz, freír el plátano y el huevo, mezclar con pollo desmenuzado."
        ),
        Receta(
            nombre = "Arroz a la valenciana",
            ingredientes = listOf("Arroz", "Pollo", "Tomate", "Ajo"),
            preparacion = "Preparar el arroz con pollo, tomate y ajo sofrito."
        ),
        Receta(
            nombre = "Prueba simple",
            ingredientes = listOf("Arroz", "Pollo"),
            preparacion = "Solo arroz y pollo mezclados."
        )
    )

    fun buscarRecetasPorIngredientes(ingredientesSeleccionados: List<String>): List<Receta> {
        return recetas.filter { receta ->
            ingredientesSeleccionados.all { seleccionado ->
                receta.ingredientes.any { ingrediente ->
                    ingrediente.trim().equals(seleccionado.trim(), ignoreCase = true)
                }
            }
        }
    }

    fun agregarReceta(receta: Receta) {
        recetas.add(receta)
    }

    fun obtenerTodas(): List<Receta> = recetas
}