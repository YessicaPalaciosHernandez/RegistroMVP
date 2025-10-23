package com.example.registro.modelo

import com.example.registro.contrato.RegistroContrato

class ModeloRegistro: RegistroContrato.Modelo {

    override fun calcularColegiatura(promedio: Float): Int {
        val colegiaturaBase = 1500

        return when {
            promedio >= 9.5f -> {
                // 60% del total (40% de descuento)
                (colegiaturaBase * 0.60).toInt()
            }
            promedio >= 8.5f -> {
                // 80% del total (20% de descuento)
                (colegiaturaBase * 0.80).toInt()
            }
            else -> {
                colegiaturaBase
            }
        }
    }
}