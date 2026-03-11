package com.mexiti.costogasolina

import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performTextInput
import org.junit.Rule
import org.junit.Test
import java.text.NumberFormat
import java.util.Locale

class CalcularMontoUITest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun calcularMonto_22_35_40() {

        composeTestRule.setContent {
            CostGasLayout()
        }

        // ingresar precio por litro
        composeTestRule
            .onNodeWithText("Ingresa precio por litro de Gasolina")
            .performTextInput("22.35")

        // ingresar litros
        composeTestRule
            .onNodeWithText("Litros")
            .performTextInput("40")

        val montoEsperado =
            NumberFormat.getCurrencyInstance(Locale.US).format(894.0)

        composeTestRule
            .onNodeWithText("Monto Total: $montoEsperado")
            .assertExists()
    }
}