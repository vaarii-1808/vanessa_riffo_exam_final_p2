package com.example.app_service_basic.conexion

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.app_service_basic.dao.MedidorDao
import com.example.app_service_basic.model.Medidor

@Database(entities = [Medidor::class], version = 1)
abstract class AppDatabase : RoomDatabase() {

    abstract fun medidorDao(): MedidorDao

    companion object {
        @Volatile private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "mediciones_db"
                )
                .fallbackToDestructiveMigration()
                .build()
                INSTANCE = instance
                instance
            }
        }
    }
}
