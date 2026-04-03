package com.example.learnkotlin.ui.calculator

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.learnkotlin.ui.components.CalculatorButton

@Composable
fun CalculatorScreen(modifier: Modifier = Modifier) {
    var number1 by remember { mutableStateOf("") }
    var number2 by remember { mutableStateOf("") }
    var operator by remember { mutableStateOf<String?>(null) }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        // Display area
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
                .padding(vertical = 32.dp),
            contentAlignment = Alignment.BottomEnd
        ) {
            Text(
                text = (number1 + (operator ?: "") + number2).ifEmpty { "0" },
                textAlign = TextAlign.End,
                fontSize = 80.sp,
                fontWeight = FontWeight.Light,
                color = MaterialTheme.colorScheme.onBackground,
                lineHeight = 80.sp
            )
        }

        // Button Grid
        val buttonModifier = Modifier
            .aspectRatio(1f)
            .weight(1f)

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            CalculatorButton(symbol = "AC", modifier = buttonModifier, color = MaterialTheme.colorScheme.errorContainer) {
                number1 = ""
                number2 = ""
                operator = null
            }
            CalculatorButton(symbol = "/", modifier = buttonModifier, color = MaterialTheme.colorScheme.primaryContainer) {
                if (number1.isNotEmpty()) operator = "/"
            }
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            listOf("7", "8", "9", "*").forEach { symbol ->
                val isOperator = symbol == "*"
                CalculatorButton(
                    symbol = symbol,
                    modifier = buttonModifier,
                    color = if (isOperator) MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.secondaryContainer
                ) {
                    if (isOperator) {
                        if (number1.isNotEmpty()) operator = "*"
                    } else {
                        if (operator == null) number1 += symbol else number2 += symbol
                    }
                }
            }
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            listOf("4", "5", "6", "-").forEach { symbol ->
                val isOperator = symbol == "-"
                CalculatorButton(
                    symbol = symbol,
                    modifier = buttonModifier,
                    color = if (isOperator) MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.secondaryContainer
                ) {
                    if (isOperator) {
                        if (number1.isNotEmpty()) operator = "-"
                    } else {
                        if (operator == null) number1 += symbol else number2 += symbol
                    }
                }
            }
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            listOf("1", "2", "3", "+").forEach { symbol ->
                val isOperator = symbol == "+"
                CalculatorButton(
                    symbol = symbol,
                    modifier = buttonModifier,
                    color = if (isOperator) MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.secondaryContainer
                ) {
                    if (isOperator) {
                        if (number1.isNotEmpty()) operator = "+"
                    } else {
                        if (operator == null) number1 += symbol else number2 += symbol
                    }
                }
            }
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            CalculatorButton(symbol = "0", modifier = Modifier.aspectRatio(2f).weight(2f)) {
                if (operator == null) number1 += "0" else number2 += "0"
            }
            CalculatorButton(symbol = "=", modifier = buttonModifier, color = MaterialTheme.colorScheme.tertiaryContainer) {
                if (number1.isNotEmpty() && number2.isNotEmpty() && operator != null) {
                    val res = when (operator) {
                        "+" -> number1.toDouble() + number2.toDouble()
                        "-" -> number1.toDouble() - number2.toDouble()
                        "*" -> number1.toDouble() * number2.toDouble()
                        "/" -> number1.toDouble() / number2.toDouble()
                        else -> 0.0
                    }
                    number1 = res.toString().removeSuffix(".0")
                    number2 = ""
                    operator = null
                }
            }
        }
    }
}
