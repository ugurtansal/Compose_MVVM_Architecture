package com.ugurtansal.mvvm_example.mvvm_arch.view_model

import androidx.lifecycle.ViewModel

class MainPageViewModel: ViewModel() {
    var result: String = "0"

    fun addCalculation(firstNum: String, secondNum: String) {
        result= (firstNum.toInt() + secondNum.toInt() ?: 0).toString()
    }

    fun multiplyCalculation(firstNum: String, secondNum: String) {
         result= (firstNum.toInt() * secondNum.toInt() ?: 0).toString()
    }
}