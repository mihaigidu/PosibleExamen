package com.example.posibleexamen

import androidx.compose.ui.graphics.Color

// Colores del enunciado [cite: 13-21]
val Color82A1D1 = Color(0xFF82A1D1)
val Color5572B2 = Color(0xFF5572B2)
val Color344C92 = Color(0xFF344C92)
val BlueNav = Color(0xFF1C2751)     // Barra de navegación
val Color8A9586 = Color(0xFF8A9586)
val Color4898BB = Color(0xFF4898BB)
val Color48AABB = Color(0xFF48AABB)
val Color308B85 = Color(0xFF308885)
val Color364889 = Color(0xFF364889)

// Modelo de datos para la inscripción
data class Persona(
    val nombre: String,
    val dni: String,
    val edad: Int,
    val sexo: String,
    val email: String,
    val telefono: String,
    val habilidades: String
)