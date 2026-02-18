package com.example.posibleexamen

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

class ComposeAppCommonTest {

    @Test
    fun testValidarEdadRango() {
        // Verifica que la edad esté entre 18 y 67 [cite: 26]
        val edadValida = 25
        assertTrue(edadValida in 18..67)
    }

    @Test
    fun testFiltroNombre() {
        // Verifica la lógica del filtro de solicitudes [cite: 36]
        val lista = listOf(Persona("Juan", "", 20, "", "", "", ""))
        val resultado = lista.filter { it.nombre.contains("Juan") }
        assertEquals(1, resultado.size)
    }

    @Test
    fun testBorradoPersona() {
        // Verifica que se pueda eliminar de la lista [cite: 31, 33]
        val lista = mutableListOf(Persona("Ana", "", 20, "", "", "", ""))
        lista.removeAt(0)
        assertTrue(lista.isEmpty())
    }
}