package com.example.kidscalculator

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            KidsCalculatorApp()
        }
    }
}

@Composable
fun KidsCalculatorApp() {
    var number1 by remember { mutableStateOf("") }
    var number2 by remember { mutableStateOf("") }
    var result by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        OutlinedTextField(
            value = number1,
            onValueChange = { number1 = it },
            label = { Text("Number 1") }
        )
        Spacer(modifier = Modifier.height(8.dp))
        OutlinedTextField(
            value = number2,
            onValueChange = { number2 = it },
            label = { Text("Number 2") }
        )
        Spacer(modifier = Modifier.height(16.dp))
        Button(onClick = {
            try {
                val num1 = number1.toDouble()
                val num2 = number2.toDouble()
                result = (num1 + num2).toString()
            } catch (e: NumberFormatException) {
                result = "Invalid Input"
            }
        }) {
            Text("Add")
        }
        Spacer(modifier = Modifier.height(8.dp))
        Text("Result: $result")
    }
}


@Preview(showBackground = true)
@Composable
fun DefaultPreview() {
    KidsCalculatorApp()
}