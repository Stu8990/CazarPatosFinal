package com.stuart.palma.cazarpatos

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.util.Patterns
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.ktx.auth
import com.google.firebase.ktx.Firebase

class RegisterActivity : AppCompatActivity() {

    private lateinit var editTextEmail: EditText
    private lateinit var editTextPassword: EditText
    private lateinit var editTextConfirmPassword: EditText
    private lateinit var buttonRegister: Button
    private lateinit var buttonBackToLogin: Button
    private lateinit var auth: FirebaseAuth

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_register)

        // Inicialización de variables
        auth = Firebase.auth
        editTextEmail = findViewById(R.id.editTextEmail)
        editTextPassword = findViewById(R.id.editTextPassword)
        editTextConfirmPassword = findViewById(R.id.editTextConfirmPassword)
        buttonRegister = findViewById(R.id.buttonRegister)
        buttonBackToLogin = findViewById(R.id.buttonBackToLogin)

        // Evento clic botón registrar
        buttonRegister.setOnClickListener {
            val email = editTextEmail.text.toString().trim()
            val password = editTextPassword.text.toString()
            val confirmPassword = editTextConfirmPassword.text.toString()

            if (validateInput(email, password, confirmPassword)) {
                registerUser(email, password)
            }
        }

        // Evento clic botón regresar a login
        buttonBackToLogin.setOnClickListener {
            finish() // Regresa a la actividad anterior
        }
    }

    private fun validateInput(email: String, password: String, confirmPassword: String): Boolean {
        // Validar email vacío
        if (email.isEmpty()) {
            editTextEmail.error = getString(R.string.error_email_required)
            editTextEmail.requestFocus()
            return false
        }

        // Validar formato de email
        if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            editTextEmail.error = getString(R.string.error_invalid_email)
            editTextEmail.requestFocus()
            return false
        }

        // Validar contraseña vacía
        if (password.isEmpty()) {
            editTextPassword.error = getString(R.string.error_password_required)
            editTextPassword.requestFocus()
            return false
        }

        // Validar longitud mínima de contraseña
        if (password.length < 6) {
            editTextPassword.error = getString(R.string.error_password_min_length_6)
            editTextPassword.requestFocus()
            return false
        }

        // Validar confirmación de contraseña vacía
        if (confirmPassword.isEmpty()) {
            editTextConfirmPassword.error = getString(R.string.error_confirm_password_required)
            editTextConfirmPassword.requestFocus()
            return false
        }

        // Validar que las contraseñas coincidan
        if (password != confirmPassword) {
            editTextConfirmPassword.error = getString(R.string.error_passwords_not_match)
            editTextConfirmPassword.requestFocus()
            return false
        }

        return true
    }

    private fun registerUser(email: String, password: String) {
        auth.createUserWithEmailAndPassword(email, password)
            .addOnCompleteListener(this) { task ->
                if (task.isSuccessful) {
                    Log.d(EXTRA_REGISTER, "createUserWithEmail:success")
                    Toast.makeText(this, getString(R.string.success_user_registered), Toast.LENGTH_SHORT).show()

                    // Regresar a pantalla de login
                    finish()
                } else {
                    Log.w(EXTRA_REGISTER, "createUserWithEmail:failure", task.exception)
                    Toast.makeText(this, task.exception?.message ?: getString(R.string.error_registration_failed),
                        Toast.LENGTH_LONG).show()
                }
            }
    }

    companion object {
        const val EXTRA_REGISTER = "EXTRA_REGISTER"
    }
}