package com.mexiti.costogasolina

import org.junit.Assert.assertEquals
import org.junit.Test
import java.text.NumberFormat
import java.util.Locale

class CalcularMontoTest {

    @Test
    fun calcularMonto_22_35_40() {

        val precio = 22.35
        val litros = 40.0
        val darPropina = false
        val propina = 0.0

        val montoEsperado =
            NumberFormat.getCurrencyInstance(Locale.US).format(894.0)

        val montoActual =
            calcularMonto(precio, litros, darPropina, propina)

        assertEquals(montoEsperado, montoActual)
    }
}