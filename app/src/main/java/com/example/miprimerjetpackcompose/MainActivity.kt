package com.example.miprimerjetpackcompose

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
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

@Preview(showBackground = true)
@Composable
fun MiPrimerComposablePreview() {
    MiPrimerComposable()
}