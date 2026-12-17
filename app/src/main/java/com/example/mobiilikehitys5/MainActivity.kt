package com.example.mobiilikehitys5

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import java.util.Locale

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            BmiCalculatorApp()
        }
    }
}

@Composable
private fun BmiCalculatorApp(bmiViewModel: BmiViewModel = viewModel()) {
    MaterialTheme(
        colorScheme = lightColorScheme(primary = Color(0xFF344A80)),
    ) {
        Surface(modifier = Modifier.fillMaxSize()) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp),
                verticalArrangement = Arrangement.Top,
            ) {
                Text(
                    text = stringResource(R.string.calculator_title),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 12.dp),
                    color = MaterialTheme.colorScheme.primary,
                    fontSize = 24.sp,
                    textAlign = TextAlign.Center,
                )
                Spacer(modifier = Modifier.height(8.dp))
                OutlinedTextField(
                    value = bmiViewModel.height,
                    onValueChange = bmiViewModel::updateHeight,
                    modifier = Modifier.fillMaxWidth(),
                    label = { Text(stringResource(R.string.height_label)) },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                    singleLine = true,
                )
                Spacer(modifier = Modifier.height(20.dp))
                OutlinedTextField(
                    value = bmiViewModel.weight,
                    onValueChange = bmiViewModel::updateWeight,
                    modifier = Modifier.fillMaxWidth(),
                    label = { Text(stringResource(R.string.weight_label)) },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                    singleLine = true,
                )
                Spacer(modifier = Modifier.height(20.dp))
                Text(
                    text = bmiViewModel.bmi?.let {
                        stringResource(
                            R.string.bmi_result,
                            String.format(Locale.getDefault(), "%.1f", it),
                        )
                    } ?: stringResource(R.string.invalid_measurements),
                )
            }
        }
    }
}
