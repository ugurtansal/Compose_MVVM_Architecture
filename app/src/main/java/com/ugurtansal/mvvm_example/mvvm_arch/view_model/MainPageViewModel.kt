package com.ugurtansal.mvvm_example.mvvm_arch.view_model

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.ugurtansal.mvvm_example.mvvm_arch.repositories.MathRepo

class MainPageViewModel: ViewModel() {
    var result= MutableLiveData<String>()
    var mrepo= MathRepo()

    init {
        result= mrepo.getResult()
    }

    fun addCalculation(firstNum: String, secondNum: String) {
       mrepo.addCalculation(firstNum,secondNum)
    }

    fun multiplyCalculation(firstNum: String, secondNum: String) {
        mrepo.multiplyCalculation(firstNum,secondNum)
    }
}