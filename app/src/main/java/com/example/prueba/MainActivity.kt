package com.example.prueba

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.core.content.ContextCompat
import java.text.SimpleDateFormat
import java.util.*


class MainActivity : AppCompatActivity() {

    // Referencias a los elementos de la interfaz (XML)
    private lateinit var estadoPuertaTextView: TextView
    private lateinit var registrosTextView: TextView
    private lateinit var abrirPuertaButton: Button

    // Variables de estado del sistema
    private var estaCerrada: Boolean = true // Rojo = Cerrada (Por Convención de la Tarea)
    private var contadorAperturas: Int = 0

    // Handler para simular el cierre automático después de un tiempo
    private val handler = Handler(Looper.getMainLooper())

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Inicializar las referencias
        estadoPuertaTextView = findViewById(R.id.text_estado_puerta)
        registrosTextView = findViewById(R.id.text_registros)
        abrirPuertaButton = findViewById(R.id.btn_abrir)

        // Configurar el color inicial (Rojo = Cerrada)
        actualizarUI()

        // Listener del botón
        abrirPuertaButton.setOnClickListener {
            if (estaCerrada) {
                abrirPuerta()
            } else {
                Toast.makeText(this, "La puerta ya está abierta.", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun obtenerTimestamp(): String {
        return SimpleDateFormat("HH:mm:ss", Locale.getDefault()).format(Date())
    }

    private fun actualizarUI() {
        val texto: String
        val colorFondo: Int

        // Lógica de color invertida: ROJO = CERRADA, VERDE = ABIERTA
        if (estaCerrada) {
            colorFondo = ContextCompat.getColor(this, android.R.color.holo_red_dark) // Rojo
            texto = "CERRADA"
            abrirPuertaButton.isEnabled = true
        } else {
            colorFondo = ContextCompat.getColor(this, android.R.color.holo_green_dark) // Verde
            texto = "ABIERTA"
            abrirPuertaButton.isEnabled = false
        }

        estadoPuertaTextView.setBackgroundColor(colorFondo)
        estadoPuertaTextView.text = texto
    }

    private fun agregarRegistro(evento: String) {
        val timestamp = obtenerTimestamp()
        val registroActual = registrosTextView.text.toString()

        // Formato: [HH:mm:ss] Puerta Principal -> ESTADO
        val nuevoRegistro = "[$timestamp] Puerta Principal -> $evento\n"

        // Mostrar registros y el contador
        registrosTextView.text = nuevoRegistro + registroActual

        // Actualizar el contador en la vista
        actualizarContadorEnRegistro()
    }

    private fun actualizarContadorEnRegistro() {
        // En un modelo simple, reemplazamos la línea del contador.
        val registroActualizado = registrosTextView.text.toString().replace(
            Regex("Contador de Aperturas: \\d+"),
            "Contador de Aperturas: $contadorAperturas"
        )
        registrosTextView.text = registroActualizado
    }

    private fun abrirPuerta() {
        // 1. Cambiar estado y UI a Abierta (Verde)
        estaCerrada = false
        contadorAperturas++
        actualizarUI()
        agregarRegistro("ABIERTA")

        // 2. Simular el cierre automático después de 3 segundos
        handler.postDelayed({
            cerrarPuerta()
        }, 3000) // 3000 milisegundos = 3 segundos
    }

    private fun cerrarPuerta() {
        // 1. Cambiar estado y UI a Cerrada (Rojo)
        estaCerrada = true
        actualizarUI()
        agregarRegistro("CERRADA")
    }
}