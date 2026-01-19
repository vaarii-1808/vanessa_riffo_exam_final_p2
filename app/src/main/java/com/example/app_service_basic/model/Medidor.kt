package com.example.app_service_basic.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "medidor")
data class Medidor(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val tipo: String,
    val monto: Double,
    val fecha: String
)