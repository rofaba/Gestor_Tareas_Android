package com.example.todo_app

import android.content.Intent
import android.os.Bundle
import android.util.Patterns
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import androidx.lifecycle.lifecycleScope
import com.google.android.material.textfield.TextInputEditText
import com.google.android.material.textfield.TextInputLayout
import kotlinx.coroutines.flow.firstOrNull
import kotlinx.coroutines.launch

class Login : AppCompatActivity() {

    private lateinit var userPreferencesRepository: UserPreferencesRepository
    private lateinit var etEmail: TextInputEditText
    private lateinit var etPassword: TextInputEditText
    private lateinit var tilEmail: TextInputLayout
    private lateinit var tilPassword: TextInputLayout

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        val toolbar: Toolbar = findViewById(R.id.toolbar)
        setSupportActionBar(toolbar)

        userPreferencesRepository = UserPreferencesRepository(this)
        etEmail = findViewById(R.id.et_email)
        etPassword = findViewById(R.id.et_password)
        tilEmail = findViewById(R.id.til_email)
        tilPassword = findViewById(R.id.til_password)
    }

    private fun validateFields(): Boolean {
        val email = etEmail.text.toString().trim()
        val password = etPassword.text.toString().trim()
        var isValid = true

        if (email.isEmpty()) {
            tilEmail.error = "El correo electrónico no puede estar vacío."
            isValid = false
        } else if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            tilEmail.error = "Por favor, introduce un correo electrónico válido."
            isValid = false
        } else {
            tilEmail.error = null
        }

        if (password.isEmpty()) {
            tilPassword.error = "La contraseña no puede estar vacía."
            isValid = false
        } else if (password.length < 8) {
            tilPassword.error = "La contraseña debe tener al menos 8 caracteres."
            isValid = false
        } else {
            tilPassword.error = null
        }

        return isValid
    }

    fun register(view: View) {
        if (!validateFields()) return

        val email = etEmail.text.toString().trim()
        val password = etPassword.text.toString().trim()

        lifecycleScope.launch {
            val existingUser = userPreferencesRepository.userEmail.firstOrNull()
            if (existingUser.isNullOrEmpty()) {
                userPreferencesRepository.saveUserCredentials(email, password)
                Toast.makeText(this@Login, "¡Registro exitoso! Ahora puedes iniciar sesión.", Toast.LENGTH_LONG).show()
            } else {
                Toast.makeText(this@Login, "Ya hay un usuario registrado. Por favor, inicia sesión.", Toast.LENGTH_SHORT).show()
            }
        }
    }

    fun login(view: View) {
        if (!validateFields()) return

        val email = etEmail.text.toString().trim()
        val password = etPassword.text.toString().trim()

        lifecycleScope.launch {
            val savedEmail = userPreferencesRepository.userEmail.firstOrNull()
            val savedPassword = userPreferencesRepository.userPassword.firstOrNull()

            if (savedEmail.isNullOrEmpty()) {
                Toast.makeText(this@Login, "No hay ningún usuario registrado. Por favor, regístrate primero.", Toast.LENGTH_LONG).show()
                return@launch
            }

            if (email == savedEmail && password == savedPassword) {
                Toast.makeText(this@Login, "¡Login exitoso!", Toast.LENGTH_SHORT).show()
                val intent = Intent(this@Login, MainActivity::class.java)
                startActivity(intent)
                finish()
            } else {
                Toast.makeText(this@Login, "Credenciales incorrectas. Inténtalo de nuevo.", Toast.LENGTH_SHORT).show()
            }
        }
    }
}