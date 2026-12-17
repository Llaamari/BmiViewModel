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

    val bmi: Double?
        get() {
            val heightValue = height.replace(',', '.').toDoubleOrNull()
            val weightValue = weight.replace(',', '.').toDoubleOrNull()

            if (heightValue == null || weightValue == null) {
                return null
            }

            if (!heightValue.isFinite() || !weightValue.isFinite()) {
                return null
            }

            if (heightValue <= 0 || weightValue <= 0) {
                return null
            }

            val result = weightValue / (heightValue * heightValue)

            return result.takeIf { it.isFinite() && it > 0 }
        }

    fun updateHeight(value: String) {
        height = value
    }

    fun updateWeight(value: String) {
        weight = value
    }
}
