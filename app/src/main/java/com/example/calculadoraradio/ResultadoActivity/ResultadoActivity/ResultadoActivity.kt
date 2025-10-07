package com.example.calculadora

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import kotlin.math.sqrt
import kotlin.math.abs

class ResultadoActivity : AppCompatActivity() {

    private lateinit var tvEcuacion: TextView
    private lateinit var tvTipoResultado: TextView
    private lateinit var tvDiscriminante: TextView
    private lateinit var tvResultado: TextView
    private lateinit var btnVolver: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_resultado)

        // Inicializar vistas
        tvEcuacion = findViewById(R.id.tvEcuacion)
        tvTipoResultado = findViewById(R.id.tvTipoResultado)
        tvDiscriminante = findViewById(R.id.tvDiscriminante)
        tvResultado = findViewById(R.id.tvResultado)
        btnVolver = findViewById(R.id.btnVolver)

        // Obtener datos del Intent
        val a = intent.getDoubleExtra("COEF_A", 0.0)
        val b = intent.getDoubleExtra("COEF_B", 0.0)
        val c = intent.getDoubleExtra("COEF_C", 0.0)

        // Mostrar la ecuación
        mostrarEcuacion(a, b, c)

        // Calcular y mostrar resultados
        calcularRaices(a, b, c)

        // Configurar botón volver
        btnVolver.setOnClickListener {
            finish()
        }
    }

    private fun mostrarEcuacion(a: Double, b: Double, c: Double) {
        val signB = if (b >= 0) "+" else ""
        val signC = if (c >= 0) "+" else ""
        tvEcuacion.text = "${formatearNumero(a)}x² $signB ${formatearNumero(b)}x $signC ${formatearNumero(c)} = 0"
    }

    private fun formatearNumero(num: Double): String {
        return if (num % 1.0 == 0.0) {
            num.toInt().toString()
        } else {
            String.format("%.2f", num)
        }
    }

    private fun calcularRaices(a: Double, b: Double, c: Double) {
        // Calcular discriminante: b² - 4ac
        val discriminante = (b * b) - (4 * a * c)

        // Mostrar discriminante
        tvDiscriminante.text = "Discriminante (Δ) = %.4f".format(discriminante)

        // Evaluar el discriminante y calcular las raíces
        when {
            discriminante > 0 -> {
                // Dos raíces reales diferentes
                tvTipoResultado.text = "✓ Dos raíces reales diferentes"

                val raiz1 = (-b + sqrt(discriminante)) / (2 * a)
                val raiz2 = (-b - sqrt(discriminante)) / (2 * a)

                tvResultado.text = buildString {
                    append("x₁ = %.4f\n\n".format(raiz1))
                    append("x₂ = %.4f\n\n".format(raiz2))
                    append("La parábola cruza el eje X en dos puntos")
                }
            }

            abs(discriminante) < 0.0001 -> {  // Consideramos muy cercano a cero
                // Una raíz real doble
                tvTipoResultado.text = "✓ Una raíz real (doble)"

                val raiz = -b / (2 * a)

                tvResultado.text = buildString {
                    append("x = %.4f\n\n".format(raiz))
                    append("La parábola toca el eje X en un solo punto\n")
                    append("(vértice de la parábola)")
                }
            }

            else -> {
                // Raíces complejas
                tvTipoResultado.text = "⚠ Raíces complejas (imaginarias)"

                val parteReal = -b / (2 * a)
                val parteImaginaria = sqrt(-discriminante) / (2 * a)

                tvResultado.text = buildString {
                    append("x₁ = %.4f + %.4fi\n\n".format(parteReal, parteImaginaria))
                    append("x₂ = %.4f - %.4fi\n\n".format(parteReal, parteImaginaria))
                    append("La parábola NO cruza el eje X\n")
                    append("(no hay soluciones reales)")
                }
            }
        }
    }
}