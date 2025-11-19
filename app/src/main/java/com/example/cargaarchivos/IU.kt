package com.example.cargaarchivos

import android.R.attr.text
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Label
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Composable
@Preview(showBackground = true)
fun ViewAll(){
    val myViewModel: MyViewModel = MyViewModel()
    Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
        Greeting(
            modifier = Modifier.padding(innerPadding),
            myViewModel
        )
    }
}

@Composable
fun Greeting(modifier: Modifier, myViewModel: MyViewModel) {
    var _enable = Datos.currentState.collectAsState().value.botonIniciar
    Column(
        modifier = modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally
    ){
        Text(
            text = Datos.currentState.collectAsState().value.mensajeEstado,
            style = MaterialTheme.typography.headlineSmall,
            color = MaterialTheme.colorScheme.primary,
            fontStyle = MaterialTheme.typography.headlineLarge.fontStyle,
            modifier = Modifier.padding(16.dp)
        )
        barraDeCarga()
        Button(
            enabled = _enable,
            onClick = {myViewModel.presionar()}
        ){
            Text(text = Datos.currentState.collectAsState().value.mensajeBoton)
        }



    }
}



@Composable
fun barraDeCarga() {


    val progreso: Float = Datos.progreso.collectAsState().value


    val fraccionBarra: Float = (progreso / 100f).coerceIn(0f, 1f)



    Column(modifier = Modifier.padding(16.dp)) {
        Text(
            text = "Nivel de carga",
            style = MaterialTheme.typography.titleMedium
        )
        Spacer(modifier = Modifier.height(8.dp))
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(24.dp)
                .clip(RoundedCornerShape(12.dp))
                .background(Color.LightGray)
        ) {
            Box(
                modifier = Modifier
                    .fillMaxHeight()
                    .fillMaxWidth(fraccionBarra)
                    .background(Color(0xFF6A1B9A))
            )
        }
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = "${(progreso).toInt()}%",
            style = MaterialTheme.typography.bodySmall
        )
    }

}