package com.example.bmiviewmodel.ui.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

class BmiViewModel : ViewModel() {

    var height by mutableStateOf("")
        private set

    var weight by mutableStateOf("")
        private set

    fun updateHeight(value: String) {
        height = value
    }

    fun updateWeight(value: String) {
        weight = value
    }
}
