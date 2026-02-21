package com.ugurtansal.mvvm_example.mvvm_arch.repositories

import androidx.lifecycle.MutableLiveData

class MathRepo(){
    var mathResult= MutableLiveData<String>()

    init {
        mathResult= MutableLiveData<String>("0")
    }

    fun getResult(): MutableLiveData<String> {
        return mathResult
    }

    fun addCalculation(firstNum: String, secondNum: String) {
        val resultCalc=(firstNum.toInt() + secondNum.toInt() ?: 0).toString()
        mathResult.value=resultCalc
    }

    fun multiplyCalculation(firstNum: String, secondNum: String) {
        val resultCalc= (firstNum.toInt() * secondNum.toInt() ?: 0).toString()
        mathResult.value=resultCalc
    }
}