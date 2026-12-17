package com.example.mobiilikehitys5

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

class BmiViewModel : ViewModel() {
    var height by mutableStateOf("1.88")
        private set

    var weight by mutableStateOf("90")
        private set

    val bmi: Double?
        get() {
            val heightInMeters = height.toDoubleOrNull() ?: return null
            val weightInKilograms = weight.toDoubleOrNull() ?: return null
            if (!heightInMeters.isFinite() || heightInMeters <= 0.0) return null
            if (!weightInKilograms.isFinite() || weightInKilograms < 0.0) return null
            return weightInKilograms / (heightInMeters * heightInMeters)
        }

    fun updateHeight(value: String) {
        height = value.replace(',', '.')
    }

    fun updateWeight(value: String) {
        weight = value.replace(',', '.')
    }
}
