package com.example.app_service_basic.navigation

import android.app.Application
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.app_service_basic.ui.theme.screens.AgregarServicioScreen
import com.example.app_service_basic.ui.theme.screens.ServicioScreen
import com.example.app_service_basic.ui.theme.screens.RegistroMedidorScreen
import com.example.app_service_basic.viewmodel.MedidorViewModel

@Composable
fun AppNavegacion(){
    val navController = rememberNavController()

    // Se usa factory para asegurar que el ViewModel reciba el contexto
    val context = LocalContext.current
    val viewModel: MedidorViewModel = viewModel(
        factory = MedidorViewModel.Factory(context.applicationContext as Application)
    )

    NavHost(navController, startDestination = "Servicio") {
        composable("Servicio") { 
            ServicioScreen(navController, viewModel) 
        }
        composable("RegistroMedidor") { 
            RegistroMedidorScreen(navController, viewModel) 
        }
        composable("AgregarServicio") { 
            AgregarServicioScreen(navController, viewModel) 
        }
    }
}
