package com.example.registro.contrato

interface RegistroContrato {
    interface Modelo {
        fun calcularColegiatura(promedio: Float): Int
    }

    interface Vista {
        fun mostrarResultado(colegiatura: Int)
        fun mostrarError(mensaje: String)
    }

    interface Presentador {
        fun calcularColegiatura(promedio: Float)
        fun enviarDatos(matricula: String, nombre: String, promedio: String, carrera: String)
    }
}