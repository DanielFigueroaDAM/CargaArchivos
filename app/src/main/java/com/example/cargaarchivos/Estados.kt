package com.example.cargaarchivos


import kotlinx.coroutines.flow.MutableStateFlow

enum class EstadosCarga(val botonIniciar: Boolean, val mensajeEstado: String, val mensajeBoton: String){
    INICIO(botonIniciar = true, mensajeEstado = "INICIO", mensajeBoton = "INICIAR"),
    CARGANDO(botonIniciar = false, mensajeEstado = "CARGANDO", mensajeBoton = "CARGANDO"),
    FINALIZADO(botonIniciar = false, mensajeEstado = "FINALIZADO", mensajeBoton = "FINALIZADO")
}


object Datos{

    var currentState= MutableStateFlow(EstadosCarga.INICIO)

    var tamañoArchivo= MutableStateFlow(0.0F)

    var progreso = MutableStateFlow(0.0F)


}


fun tamañoArchivoAleatorio(){
    Datos.tamañoArchivo.value = (1..10).random().toFloat()
}