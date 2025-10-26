package com.example.formulariovalidacionsaulomar

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.*
import android.util.Patterns

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val etNombre = findViewById<EditText>(R.id.etNombre)
        val etEdad = findViewById<EditText>(R.id.etEdad)
        val etTelefono = findViewById<EditText>(R.id.etTelefono)
        val etCorreo = findViewById<EditText>(R.id.etCorreo)
        val etDireccion = findViewById<EditText>(R.id.etDireccion)
        val rbMasculino = findViewById<RadioButton>(R.id.rbMasculino)
        val rbFemenino = findViewById<RadioButton>(R.id.rbFemenino)
        val tvResultado = findViewById<TextView>(R.id.tvResultado)
        val btnEnviar = findViewById<Button>(R.id.btnEnviar)

        btnEnviar.setOnClickListener {
            val nombre = etNombre.text.toString().trim()
            val edad = etEdad.text.toString().trim()
            val telefono = etTelefono.text.toString().trim()
            val correo = etCorreo.text.toString().trim()
            val direccion = etDireccion.text.toString().trim()
            val genero = when {
                rbMasculino.isChecked -> "Masculino"
                rbFemenino.isChecked -> "Femenino"
                else -> ""
            }

            // Validaciones
            when {
                nombre.isEmpty() -> etNombre.error = "Ingresa tu nombre"
                edad.isEmpty() -> etEdad.error = "Ingresa tu edad"
                telefono.length < 10 -> etTelefono.error = "Teléfono inválido (10 dígitos)"
                !Patterns.EMAIL_ADDRESS.matcher(correo).matches() -> etCorreo.error = "Correo inválido"
                direccion.isEmpty() -> etDireccion.error = "Ingresa tu dirección"
                genero.isEmpty() -> Toast.makeText(this, "Selecciona tu género", Toast.LENGTH_SHORT).show()
                else -> {
                    tvResultado.text = "Registro exitoso:\n$nombre, $edad años, $telefono, $correo, $direccion, $genero"
                    Toast.makeText(this, "Formulario enviado correctamente ✅", Toast.LENGTH_SHORT).show()
                }
            }
        }
    }
}