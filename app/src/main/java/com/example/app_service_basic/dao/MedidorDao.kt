package com.example.app_service_basic.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.example.app_service_basic.model.Medidor
import kotlinx.coroutines.flow.Flow

@Dao
interface MedidorDao {

    @Insert
    suspend fun insertar(medidor: Medidor)

    @Query("SELECT * FROM medidor ORDER BY id DESC")
    fun mostrarMedidor(): Flow<List<Medidor>>
}