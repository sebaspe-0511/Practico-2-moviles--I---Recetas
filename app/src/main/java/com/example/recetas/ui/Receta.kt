package com.example.recetas.model

data class Receta(
    val nombre: String,
    val ingredientes: List<String>,
    val preparacion: String
)
