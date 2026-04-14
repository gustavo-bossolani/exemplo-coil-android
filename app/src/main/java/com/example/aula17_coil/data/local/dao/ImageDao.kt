package com.example.aula17_coil.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.example.aula17_coil.data.local.entity.Image
import kotlinx.coroutines.flow.Flow


@Dao
interface ImageDao {

    @Insert()
    suspend fun insertImage(image: Image)

    @Query("SELECT * FROM images")
    fun getAllImages(): Flow<List<Image>>

}