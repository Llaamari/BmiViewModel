package com.example.bmiviewmodel

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.bmiviewmodel.ui.screens.BmiScreen
import com.example.bmiviewmodel.ui.theme.BmiViewModelTheme
import com.example.bmiviewmodel.ui.viewmodel.BmiViewModel

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            BmiViewModelTheme {
                val bmiViewModel: BmiViewModel = viewModel()

                Scaffold(
                    modifier = Modifier.fillMaxSize()
                ) { innerPadding ->
                    BmiScreen(
                        height = bmiViewModel.height,
                        weight = bmiViewModel.weight,
                        bmi = bmiViewModel.bmi,
                        onHeightChange = bmiViewModel::updateHeight,
                        onWeightChange = bmiViewModel::updateWeight,
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}
