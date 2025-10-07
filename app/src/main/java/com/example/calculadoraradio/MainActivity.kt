package com.example.calculadora

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var etCoeficienteA: EditText
    private lateinit var etCoeficienteB: EditText
    private lateinit var etCoeficienteC: EditText
    private lateinit var btnCalcular: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Inicializar vistas
        etCoeficienteA = findViewById(R.id.etCoeficienteA)
        etCoeficienteB = findViewById(R.id.etCoeficienteB)
        etCoeficienteC = findViewById(R.id.etCoeficienteC)
        btnCalcular = findViewById(R.id.btnCalcular)

        // Configurar click del botón
        btnCalcular.setOnClickListener {
            validarYCalcular()
        }
    }

    private fun validarYCalcular() {
        // Obtener valores
        val aStr = etCoeficienteA.text.toString().trim()
        val bStr = etCoeficienteB.text.toString().trim()
        val cStr = etCoeficienteC.text.toString().trim()

        // Validar que no estén vacíos
        if (aStr.isEmpty() || bStr.isEmpty() || cStr.isEmpty()) {
            Toast.makeText(
                this,
                "❌ Error: Debe ingresar todos los coeficientes",
                Toast.LENGTH_LONG
            ).show()
            return
        }

        // Convertir a números
        val a = aStr.toDoubleOrNull()
        val b = bStr.toDoubleOrNull()
        val c = cStr.toDoubleOrNull()

        // Validar que sean números válidos
        if (a == null || b == null || c == null) {
            Toast.makeText(
                this,
                "❌ Error: Los coeficientes deben ser números válidos",
                Toast.LENGTH_LONG
            ).show()
            return
        }

        // Validar que 'a' no sea cero (ERROR CRÍTICO)
        if (a == 0.0) {
            Toast.makeText(
                this,
                "❌ Error: El coeficiente 'a' no puede ser cero\n\n" +
                        "Si a = 0, no es una ecuación cuadrática",
                Toast.LENGTH_LONG
            ).show()
            return
        }

        // Si todas las validaciones pasan, ir a la segunda pantalla
        val intent = Intent(this, ResultadoActivity::class.java)
        intent.putExtra("COEF_A", a)
        intent.putExtra("COEF_B", b)
        intent.putExtra("COEF_C", c)
        startActivity(intent)
    }
}