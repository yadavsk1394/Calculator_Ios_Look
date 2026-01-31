package com.example.calculator
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.draw.blur
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.calculator.ui.theme.CalculatorTheme
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.ui.graphics.graphicsLayer
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            CalculatorTheme {
                CalculatorApp()
            }
        }
    }
}

@Composable
fun CalculatorApp() {

    var display by remember { mutableStateOf("0") }
    var firstNumber by remember { mutableStateOf(0.0) }
    var operator by remember { mutableStateOf("") }
    var newInput by remember { mutableStateOf(true) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black)
            .padding(12.dp),
        verticalArrangement = Arrangement.Bottom
    ) {

        // Display
        Text(
            text = display,
            color = Color.White,
            fontSize = 48.sp,
            textAlign = TextAlign.End,
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        )

        Spacer(modifier = Modifier.height(10.dp))

        val buttons = listOf(
            listOf("AC", "+/-", "%", "÷"),
            listOf("7", "8", "9", "×"),
            listOf("4", "5", "6", "−"),
            listOf("1", "2", "3", "+"),
            listOf("0", ".", "=")
        )

        buttons.forEach { row ->
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {

                row.forEach { label ->

                    val bgColor = when (label) {
                        "AC", "+/-", "%" -> Color(0xFFA5A5A5)
                        "÷", "×", "−", "+", "=" -> Color(0xFFFF9500)
                        else -> Color(0xFF333333)
                    }

                    val textColor = when (label) {
                        "AC", "+/-", "%" -> Color.Black
                        else -> Color.White
                    }

                    CalculatorButton(
                        text = label,
                        bgColor = bgColor,
                        textColor = textColor,
                        isZero = label == "0"
                    ) {

                        when (label) {

                            "AC" -> {
                                display = "0"
                                firstNumber = 0.0
                                operator = ""
                                newInput = true
                            }

                            "+", "−", "×", "÷" -> {
                                firstNumber = display.toDouble()
                                operator = label
                                newInput = true
                            }

                            "=" -> {
                                val second = display.toDouble()
                                val result = when (operator) {
                                    "+" -> firstNumber + second
                                    "−" -> firstNumber - second
                                    "×" -> firstNumber * second
                                    "÷" -> firstNumber / second
                                    else -> 0.0
                                }

                                display = result.toString()
                                newInput = true
                            }

                            "+/-" -> {
                                display = (display.toDouble() * -1).toString()
                            }

                            "%" -> {
                                display = (display.toDouble() / 100).toString()
                            }

                            else -> {
                                if (newInput) {
                                    display = label
                                    newInput = false
                                } else {
                                    display += label
                                }
                            }
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(10.dp))
        }
    }
}

@Composable
fun CalculatorButton(
    text: String,
    bgColor: Color,
    textColor: Color,
    isZero: Boolean = false,
    onClick: () -> Unit
) {

    var pressed by remember { mutableStateOf(false) }

    val scale by animateFloatAsState(
        targetValue = if (pressed) 0.9f else 1f,
        label = ""
    )

    Button(
        onClick = {
            pressed = true
            onClick()
            pressed = false
        },
        shape = CircleShape,
        colors = ButtonDefaults.buttonColors(containerColor = bgColor),
        modifier = Modifier
            .graphicsLayer(scaleX = scale, scaleY = scale)
            .height(80.dp)
            .width(if (isZero) 170.dp else 80.dp)
    ) {
        Text(text, fontSize = 24.sp, color = textColor)
    }
    Modifier
        .background(Color.Black.copy(alpha = 0.8f))
        .blur(15.dp)
}