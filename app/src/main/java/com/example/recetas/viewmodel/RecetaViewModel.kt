package com.example.recetas.viewmodel

import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import com.example.recetas.model.Receta
import com.example.recetas.repository.RecetaRepository

open class RecetaViewModel : ViewModel() {

    private val repository = RecetaRepository()

    val ingredientesDisponibles = mutableStateListOf(
        "Lechuga", "Arroz", "Huevo", "Tomate", "Pollo", "Plátano", "Fideo largo", "Ajo"
    )

    val ingredientesSeleccionados = mutableStateListOf<String>()
    val recetasEncontradas = mutableStateListOf<Receta>()
    val recetaSeleccionada = mutableStateOf<Receta?>(null)

    val recetaNuevaNombre = mutableStateOf("")
    val recetaNuevaIngredientes = mutableStateListOf<String>()
    val recetaNuevaPreparacion = mutableStateOf("")

    fun buscarRecetas() {
        recetasEncontradas.clear()
        recetasEncontradas.addAll(
            repository.buscarRecetasPorIngredientes(ingredientesSeleccionados)
        )
    }

    fun agregarRecetaNueva() {
        val receta = Receta(
            nombre = recetaNuevaNombre.value,
            ingredientes = recetaNuevaIngredientes.toList(),
            preparacion = recetaNuevaPreparacion.value
        )
        repository.agregarReceta(receta)

        recetaNuevaIngredientes.forEach { nuevoIngrediente ->
            if (ingredientesDisponibles.none { it.equals(nuevoIngrediente, ignoreCase = true) }) {
                ingredientesDisponibles.add(nuevoIngrediente)
            }
        }

        recetaNuevaNombre.value = ""
        recetaNuevaIngredientes.clear()
        recetaNuevaPreparacion.value = ""
    }
}