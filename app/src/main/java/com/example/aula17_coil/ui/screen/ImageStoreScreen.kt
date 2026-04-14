package com.example.aula17_coil.ui.screen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.AsyncImage
import com.example.aula17_coil.img_controller.ImageStorageManager
import com.example.aula17_coil.viewmodel.ImageStoreViewModel
import kotlinx.coroutines.launch

@Composable
fun ImageStorageScreen(
    viewModel: ImageStoreViewModel = viewModel()
) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val allImages = viewModel.allImages.collectAsStateWithLifecycle()

    var imageUrl by remember { mutableStateOf("") }
    var imageDescription by remember { mutableStateOf("") }
    var isLoading by remember { mutableStateOf(false) }
    var message by remember { mutableStateOf("") }
    val imageStorageManager = remember { ImageStorageManager(context) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Top,
    ) {
        Text(
            text = "Salvar Imagem",
            modifier = Modifier.padding(bottom = 8.dp)
        )

        Spacer(modifier = Modifier.height(.16.dp))

        OutlinedTextField(
            value = imageDescription,
            onValueChange = { imageDescription = it },
            label = { Text("Descrição da Imagem") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )
        Spacer(modifier = Modifier.height(12.dp))

        OutlinedTextField(
            value = imageUrl,
            onValueChange = { imageUrl = it },
            label = { Text("URL da Imagem") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )
        Spacer(modifier = Modifier.height(12.dp))

        Button(
            onClick = {
                if (imageUrl.isBlank() || imageDescription.isBlank()) {
                    message = "Por favor, insira uma URL e uma descrição válida."
                    return@Button
                }

                scope.launch {
                    isLoading = true
                    message = ""

                    val result = imageStorageManager.downloadAndSaveImage(imageUrl, context)

                    if (result != null) {
                        viewModel.addImage(
                            description = imageDescription,
                            url = imageUrl,
                            path = result
                        )
                        message = "Imagem salva com sucesso"
                        imageUrl = ""
                        imageDescription = ""
                    } else {
                        message = "Falha ao salvar a imagem"
                    }

                    isLoading = false

                }
            }
        ) {
            Text("Baixar e salvar imagem")
        }

        Spacer(modifier = Modifier.height(16.dp))

        if (isLoading) {
            CircularProgressIndicator()
            Spacer(modifier = Modifier.height(12.dp))
        }

        if (message.isNotBlank()) {
            Text(message)
            Spacer(modifier = Modifier.height(12.dp))
        }

        Spacer(modifier = Modifier.height(16.dp))


        LazyColumn() {
            items(allImages.value) { image ->
                Column(
                    modifier = Modifier.padding(8.dp)
                ) {
                    Text(
                        text = image.description,
                        style = MaterialTheme.typography.titleMedium
                    )

                    Text(
                        text = "armazenado em: ${image.path}",
                        style = MaterialTheme.typography.bodySmall,
                        modifier = Modifier.padding(bottom = 8.dp)
                    )

                    AsyncImage(
                        model = image.path,
                        contentDescription = image.description,
                        modifier = Modifier.fillMaxWidth()
                    )

                    HorizontalDivider()
                }
            }
        }
    }
}
