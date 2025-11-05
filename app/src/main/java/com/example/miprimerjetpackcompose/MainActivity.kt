package com.example.miprimerjetpackcompose

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.miprimerjetpackcompose.ui.theme.MiPrimerJetpackComposeTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MiPrimerComposable()
        }
    }
}

@Composable
fun MiPrimerComposable(){
    Column (modifier = Modifier.fillMaxSize().padding(top = 40.dp)) {
        Row() {
            Text(text = "Mi Primera Fila")
            Spacer(modifier = Modifier.width(35.dp))
            Text(text = "Mi Segunda Fila")
        }
        Column(modifier = Modifier.fillMaxSize().padding(top = 40.dp)) {
            Text(text = "Esta es mi primera funcion")
            Spacer(modifier = Modifier.height(35.dp))
            Text(text = "Aqui esgcribimos la segunda linea")
        }
    }
}

@Composable
fun MiSegundoComposable(){
    Box(modifier = Modifier.fillMaxSize().padding(20.dp)){
        Text(text = "TopStart", modifier = Modifier.align(Alignment.TopStart))
        Text(text = "TopCenter", modifier = Modifier.align(Alignment.TopCenter))
        Text(text = "TopEnd", modifier = Modifier.align(Alignment.TopEnd))
        Text(text = "CenterStart", modifier = Modifier.align(Alignment.CenterStart))
        Text(text = "Center", modifier = Modifier.align(Alignment.Center))
        Text(text = "CenterEnd", modifier = Modifier.align(Alignment.CenterEnd))
        Text(text = "BottomStart", modifier = Modifier.align(Alignment.BottomStart))
        Text(text = "BottomCenter", modifier = Modifier.align(Alignment.BottomCenter))
        Text(text = "BottomEnd", modifier = Modifier.align(Alignment.BottomEnd))
    }
}


@Preview(showBackground = true)
@Composable
fun MiPrimerComposablePreview() {
    MiPrimerComposable()
}

@Preview(showBackground = true)
@Composable
fun MiSegundoComposablePreview() {
    MiSegundoComposable()
}