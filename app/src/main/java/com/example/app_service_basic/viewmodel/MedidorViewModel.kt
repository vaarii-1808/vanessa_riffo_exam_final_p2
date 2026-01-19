package com.example.app_service_basic.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.app_service_basic.conexion.AppDatabase
import com.example.app_service_basic.model.Medidor
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class MedidorViewModel(application: Application) : AndroidViewModel(application) {

    private val dao = AppDatabase.getDatabase(application).medidorDao()

    val listaMedidores: StateFlow<List<Medidor>> = dao.mostrarMedidor()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    fun agregarMedidor(tipo: String, monto: Double, fecha: String) {
        viewModelScope.launch {
            dao.insertar(Medidor(tipo = tipo, monto = monto, fecha = fecha))
        }
    }

    // Se usa Factory para asegurar que el ViewModel reciba el contexto de la aplicación
    class Factory(private val application: Application) : ViewModelProvider.Factory {
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            if (modelClass.isAssignableFrom(MedidorViewModel::class.java)) {
                @Suppress("UNCHECKED_CAST")
                return MedidorViewModel(application) as T
            }
            throw IllegalArgumentException("Unknown ViewModel class")
        }
    }
}
