package com.example.cargaarchivos

import androidx.compose.runtime.collectAsState
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope

import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import java.util.Locale
import kotlin.math.absoluteValue

class MyViewModel : ViewModel(){
    fun presionar(){
        Datos.currentState.value = EstadosCarga.CARGANDO
        simularLectura()


    }

    fun simularLectura(){
        tamañoArchivoAleatorio()
        val miDilay = calcularDelay()
        viewModelScope.launch {
            while (Datos.progreso.value < 100) {
                Datos.progreso.value += 10.0F
                delay(miDilay)
            }
            Datos.currentState.value = EstadosCarga.FINALIZADO
            Datos.progreso.value = 0.0F
            Datos.currentState.value = EstadosCarga.INICIO
        }
    }

    fun calcularDelay():Long{
        val tamañoArchivo = Datos.tamañoArchivo.value
        val delayArchivo = tamañoArchivo * 750
        return delayArchivo.toLong()
    }




}