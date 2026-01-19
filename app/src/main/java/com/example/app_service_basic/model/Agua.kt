package com.example.app_service_basic.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "agua")
data class Agua(
    @PrimaryKey(autoGenerate = true)
    val db: Int = 0,
    override val id: String = "",
    override val nombre: String = "",
    override val monto: Double = 0.0,
    override val fecha: String = ""
): Servicios(id, nombre, monto, fecha)
