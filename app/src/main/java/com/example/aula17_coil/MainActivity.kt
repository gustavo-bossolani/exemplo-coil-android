package com.example.aula17_coil

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import coil.request.ImageRequest
import coil.transform.CircleCropTransformation
import com.example.aula17_coil.ui.screen.ImageStorageScreen
import com.example.aula17_coil.ui.theme.Aula17_coilTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Surface() {
                Column() {
                    ImageStorageScreen()
                }
            }
        }
    }
}


@Composable
@Preview
fun MyImage() {
    AsyncImage(
        model = ImageRequest.Builder(LocalContext.current)
            .data("https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcR1EPb7kgseGvIMzxnrNXl2Q6HUgCSzHmkLhw&s")
            .transformations(CircleCropTransformation())
            .crossfade(true)
            .build(),
        contentDescription = "Android Logo",
        modifier = Modifier.fillMaxWidth(),
        contentScale = ContentScale.Fit
    )
}