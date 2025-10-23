package com.example.registro.presentador

import com.example.registro.contrato.RegistroContrato
import com.example.registro.modelo.ModeloRegistro

class PresentadorRegistro(private val vista: RegistroContrato.Vista) : RegistroContrato.Presentador{
    private val modelo: RegistroContrato.Modelo = ModeloRegistro()

    override fun calcularColegiatura(promedio: Float) {
        val colegiatura = modelo.calcularColegiatura(promedio)
        vista.mostrarResultado(colegiatura)
    }

    override fun enviarDatos(matricula: String, nombre: String, promedio: String, carrera: String) {
        // Validaciones
        if (matricula.isEmpty() || nombre.isEmpty() || promedio.isEmpty() || carrera.isEmpty()) {
            vista.mostrarError("Todos los campos son obligatorios")
            return
        }

        try {
            val promedioFloat = promedio.toFloat()

            if (promedioFloat < 0 || promedioFloat > 10) {
                vista.mostrarError("El promedio debe estar entre 0 y 10")
                return
            }

            calcularColegiatura(promedioFloat)

        } catch (e: NumberFormatException) {
            vista.mostrarError("Promedio invalido")
        }
    }





}