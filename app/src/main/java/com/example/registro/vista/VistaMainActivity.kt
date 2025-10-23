package com.example.registro.vista

import android.content.Intent
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.Spinner
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.registro.R
import com.example.registro.contrato.RegistroContrato
import com.example.registro.presentador.PresentadorRegistro

class VistaMainActivity : AppCompatActivity(), RegistroContrato.Vista {
    private lateinit var presentador: PresentadorRegistro
    private lateinit var etMatricula: EditText
    private lateinit var etNombre: EditText
    private lateinit var etPromedio: EditText
    private lateinit var spinnerCarrera: Spinner
    private lateinit var btnEnviar: Button

    private var colegiaturaCalculada: Int = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_vista_main)

        presentador = PresentadorRegistro(this)
        inicializarVistas()
        configurarSpinner()
        configurarBoton()
    }

    private fun inicializarVistas() {
        etMatricula = findViewById(R.id.etMatricula)
        etNombre = findViewById(R.id.etNombre)
        etPromedio = findViewById(R.id.etPromedio)
        spinnerCarrera = findViewById(R.id.spinnerCarrera)
        btnEnviar = findViewById(R.id.btnEnviar)
    }

    private fun configurarSpinner() {
        val carreras = arrayOf(
            "Selecciona una carrera",
            "Ingenieria en TI",
            "Ingenieria civil",
            "Administracion",
            "Contaduria",
            "Mercadotecnia"
        )

        val adapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_item,
            carreras
        )
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinnerCarrera.adapter = adapter
    }

    private fun configurarBoton() {
        btnEnviar.setOnClickListener {
            val matricula = etMatricula.text.toString()
            val nombre = etNombre.text.toString()
            val promedio = etPromedio.text.toString()
            val carrera = spinnerCarrera.selectedItem.toString()

            presentador.enviarDatos(matricula, nombre, promedio, carrera)
        }
    }

    override fun mostrarResultado(colegiatura: Int) {
        colegiaturaCalculada = colegiatura

        // Crear Intent para pasar a la segunda Activity
        val intent = Intent(this, ResultadoActivity::class.java).apply {
            putExtra("MATRICULA", etMatricula.text.toString())
            putExtra("NOMBRE", etNombre.text.toString())
            putExtra("PROMEDIO", etPromedio.text.toString())
            putExtra("CARRERA", spinnerCarrera.selectedItem.toString())
            putExtra("COLEGIATURA", colegiatura)
        }
        startActivity(intent)
    }

    override fun mostrarError(mensaje: String) {
        Toast.makeText(this, mensaje, Toast.LENGTH_LONG).show()
    }

}