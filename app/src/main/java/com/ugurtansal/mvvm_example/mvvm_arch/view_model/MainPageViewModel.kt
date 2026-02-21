package com.ugurtansal.mvvm_example.mvvm_arch.view_model

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class MainPageViewModel: ViewModel() {
    var result= MutableLiveData<String>()
    init {
        result= MutableLiveData<String>("0")
    }

    fun addCalculation(firstNum: String, secondNum: String) {
        val resultCalc=(firstNum.toInt() + secondNum.toInt() ?: 0).toString()
        result.value=resultCalc
    }

    fun multiplyCalculation(firstNum: String, secondNum: String) {
         val resultCalc= (firstNum.toInt() * secondNum.toInt() ?: 0).toString()
        result.value=resultCalc
    }
}