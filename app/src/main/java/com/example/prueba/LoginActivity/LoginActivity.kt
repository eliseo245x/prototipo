package com.example.prueba
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.content.Intent
import android.widget.Toast

class LoginActivity : AppCompatActivity() {

    private lateinit var usernameEditText: EditText
    private lateinit var passwordEditText: EditText
    private lateinit var loginButton: Button

    // Credenciales simuladas (Simulando una consulta a SQLite)
    private val USER_SIMULADO = "admin"
    private val PASS_SIMULADA = "1234"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login) // Carga la interfaz del login

        // 1. Obtener referencias de la UI
        usernameEditText = findViewById(R.id.edit_username)
        passwordEditText = findViewById(R.id.edit_password)
        loginButton = findViewById(R.id.btn_login)

        // 2. Configurar el Listener del botón
        loginButton.setOnClickListener {
            realizarLoginSimulado()
        }
    }

    private fun realizarLoginSimulado() {
        val usuarioIngresado = usernameEditText.text.toString()
        val passwordIngresada = passwordEditText.text.toString()

        if (usuarioIngresado == USER_SIMULADO && passwordIngresada == PASS_SIMULADA) {
            // Éxito en la Autenticación
            Toast.makeText(this, "Autenticación exitosa", Toast.LENGTH_SHORT).show()

            // Navegar a la pantalla principal (MainActivity)
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
            finish() // Cierra la pantalla de login para que el usuario no pueda volver atrás con el botón 'back'

        } else {
            // Fallo en la Autenticación
            Toast.makeText(this, "Credenciales incorrectas. Intente de nuevo.", Toast.LENGTH_LONG).show()
        }
    }
}