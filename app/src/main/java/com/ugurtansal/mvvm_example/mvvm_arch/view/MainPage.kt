package com.ugurtansal.mvvm_example.mvvm_arch.view

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.ugurtansal.mvvm_example.mvvm_arch.view_model.MainPageViewModel
import com.ugurtansal.mvvm_example.ui.theme.MVVM_ExampleTheme

class MainPage : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MVVM_ExampleTheme {
                MainMVVMPage()
            }
        }
    }
}

@Composable
fun MainMVVMPage() {
    val tfFirstNum = remember { mutableStateOf("") }
    val tfSecondNum = remember { mutableStateOf("") }
    val result = remember { mutableStateOf("0") }
    val viewModel: MainPageViewModel= viewModel()


    Column(
        Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.SpaceEvenly,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(result.value.toString(), fontSize = 50.sp, fontWeight = FontWeight.SemiBold)

        TextField(
            tfFirstNum.value.toString(),
            onValueChange = { tfFirstNum.value = it },
            label = { Text("First Number") },
            colors = TextFieldDefaults.colors(
                unfocusedContainerColor = Color.LightGray,

                ),
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Number
            )


        )
        TextField(
            tfSecondNum.value.toString(),
            onValueChange = { tfSecondNum.value = it },
            label = { Text("Second Number") },
            colors = TextFieldDefaults.colors(
                unfocusedContainerColor = Color.LightGray,

                ),
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Number
            )
        )

        Button(onClick = {

            viewModel.addCalculation(tfFirstNum.value,tfSecondNum.value)
            result.value =viewModel.result

        }) {
            Text("Add")
        }
        Button(onClick = {
            viewModel.multiplyCalculation(tfFirstNum.value,tfSecondNum.value)
            result.value = viewModel.result

        }) {
            Text("Multiply")
        }
    }
}

