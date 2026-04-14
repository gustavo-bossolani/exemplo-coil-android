package com.example.aula17_coil.data.local.db

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.aula17_coil.data.local.dao.ImageDao
import com.example.aula17_coil.data.local.entity.Image

@Database(
    entities = [Image::class],
    version = 1,
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun getImageDao() : ImageDao
}