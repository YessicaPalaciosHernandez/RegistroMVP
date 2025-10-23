package com.example.registro.vista

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.registro.R

class ResultadoActivity : AppCompatActivity() {
    private lateinit var tvNombre: TextView
    private lateinit var tvCarrera: TextView
    private lateinit var tvPromedio: TextView
    private lateinit var tvColegiatura: TextView
    private lateinit var btnVolver: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_resultado)

        inicializarVistas()
        mostrarDatos()
    }

    private fun inicializarVistas() {
        tvNombre = findViewById(R.id.tvNombre)
        tvCarrera = findViewById(R.id.tvCarrera)
        tvPromedio = findViewById(R.id.tvPromedio)
        tvColegiatura = findViewById(R.id.tvColegiatura)
        btnVolver = findViewById(R.id.btnVolver)

        btnVolver.setOnClickListener {
            finish()
        }
    }

    private fun mostrarDatos() {
        val nombre = intent.getStringExtra("NOMBRE") ?: ""
        val carrera = intent.getStringExtra("CARRERA") ?: ""
        val promedio = intent.getStringExtra("PROMEDIO") ?: ""
        val colegiatura = intent.getIntExtra("COLEGIATURA", 0)

        tvNombre.text = "Nombre: $nombre"
        tvCarrera.text = "Carrera: $carrera"
        tvPromedio.text = "Promedio: $promedio"
        tvColegiatura.text = "Monto a pagar: $$colegiatura"
    }
}