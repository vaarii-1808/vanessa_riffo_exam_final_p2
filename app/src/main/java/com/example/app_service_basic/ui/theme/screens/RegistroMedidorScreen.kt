package com.example.app_service_basic.ui.theme.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.app_service_basic.R
import com.example.app_service_basic.viewmodel.MedidorViewModel

@Composable
fun RegistroMedidorScreen(
    navController: NavController,
    viewModel: MedidorViewModel
) {

    var tipo by remember { mutableStateOf("Agua") }
    var monto by remember { mutableStateOf("") }
    var fecha by remember { mutableStateOf("") }

    Column {

        Spacer(modifier = Modifier.height(30.dp))

        TextField(
            value = monto,
            onValueChange = { monto = it },
            label = { Text(stringResource(R.string.monto)) }
        )

        TextField(
            value = fecha,
            onValueChange = { fecha = it },
            label = { Text(stringResource(R.string.fecha)) }
        )

        Button(onClick = {
            val montoDouble = monto.toDoubleOrNull()

            if (montoDouble != null) {
                viewModel.agregarMedidor(tipo, montoDouble, fecha)
                navController.popBackStack()
            }
        }) {
            Text(stringResource(R.string.guardar))
        }
    }
}