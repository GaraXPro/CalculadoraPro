// Paquete principal del proyecto
package com.example.calculadorapro

// Importaciones básicas para Android y Compose
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.calculadorapro.ui.theme.CalculadoraProTheme

// Actividad principal de la aplicación
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // setContent define la interfaz usando Jetpack Compose
        setContent {
            CalculadoraProTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = Color.Black
                ) {
                    Calculator()
                }
            }
        }
    }
}

// Función principal de la calculadora
@Composable
fun Calculator() {
    // Variables de estado (valores que cambian en la pantalla)
    var display by remember { mutableStateOf("") }      // Número visible
    var first by remember { mutableStateOf("") }        // Primer número
    var operator by remember { mutableStateOf("") }     // Operador
    var expression by remember { mutableStateOf("") }   // Operación visible

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black)
            .padding(16.dp),
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        // ----- PANTALLA -----
        Column {

            // Muestra la operación (ej: 8 × 3)
            Text(
                text = expression,
                color = Color.Gray,
                fontSize = 20.sp,
                textAlign = TextAlign.End,
                modifier = Modifier.fillMaxWidth()
            )
            // Muestra el número o resultado
            Text(
                text = if (display.isEmpty()) "0" else display,
                color = Color.White,
                fontSize = 48.sp,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.End,
                modifier = Modifier.fillMaxWidth()
            )
        }

        // ----- BOTONES -----
        Column {
            // Cada fila envía el texto del botón presionado
            RowButtons("7","8","9","+") {
                if (it == "+") {
                    first = display
                    operator = "+"
                    expression = "$first +"
                    display = ""
                } else display += it
            }
            RowButtons("4","5","6","-") {
                if (it == "-") {
                    first = display
                    operator = "-"
                    expression = "$first -"
                    display = ""
                } else display += it
            }
            RowButtons("1","2","3","×") {
                if (it == "×") {
                    first = display
                    operator = "×"
                    expression = "$first ×"
                    display = ""
                } else display += it
            }
            RowButtons("C","0","=","÷") {
                when (it) {
                    "C" -> {
                        display = ""
                        first = ""
                        operator = ""
                        expression = ""
                    }
                    "=" -> {
                        display = calculate(first, display, operator)
                        expression = ""
                        first = ""
                        operator = ""
                    }
                    "÷" -> {
                        first = display
                        operator = "÷"
                        expression = "$first ÷"
                        display = ""
                    }
                    else -> display += it
                }
            }
        }
    }
}

// Fila de botones reutilizable
@Composable
fun RowButtons(a: String, b: String, c: String, d: String, onClick: (String) -> Unit) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        CalcButton(a) { onClick(a) }
        CalcButton(b) { onClick(b) }
        CalcButton(c) { onClick(c) }
        CalcButton(d) { onClick(d) }
    }
}

// Botón individual
@Composable
fun CalcButton(text: String, onClick: () -> Unit) {
    Button(
        onClick = onClick,
        modifier = Modifier
            .size(80.dp)
            .padding(4.dp),
        shape = RoundedCornerShape(40.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor =
                if (text in listOf("+","-","×","÷","="))
                    Color(0xFF1976D2)
                else Color(0xFF2E2E2E)
        )
    ) {
        Text(
            text = text,
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            color = Color.White
        )
    }
}

// Función que realiza los cálculos
fun calculate(a: String, b: String, op: String): String {
    val x = a.toDoubleOrNull() ?: return ""
    val y = b.toDoubleOrNull() ?: return ""

    val result = when (op) {
        "+" -> x + y
        "-" -> x - y
        "×" -> x * y
        "÷" -> if (y == 0.0) return "Error" else x / y
        else -> return b
    }

    // Elimina .0 si el resultado es entero
    return if (result % 1.0 == 0.0) {
        result.toInt().toString()
    } else {
        result.toString()
    }
}