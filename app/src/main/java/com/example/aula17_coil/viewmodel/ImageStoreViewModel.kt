package com.example.aula17_coil.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.aula17_coil.data.local.db.DatabaseProvider
import com.example.aula17_coil.data.local.entity.Image
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class ImageStoreViewModel(
    application: Application
) : AndroidViewModel(application) {
    private val db = DatabaseProvider.getDatabase(application)
    private val imageDao = db.getImageDao()

    val allImages = imageDao.getAllImages().stateIn(
        viewModelScope,
        SharingStarted.WhileSubscribed(5_000),
        emptyList()
    )

    fun addImage(description: String, url: String, path: String ) {
        viewModelScope.launch {
            imageDao.insertImage(
                Image(
                    description = description,
                    url = url,
                    path = path
                )
            )
        }
    }


}
