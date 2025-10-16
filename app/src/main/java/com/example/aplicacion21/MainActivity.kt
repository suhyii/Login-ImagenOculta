package com.example.aplicacion21

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.activity.enableEdgeToEdge

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        // AlertDialog builder
        val builder = AlertDialog.Builder(this)

        // Ajuste de padding para system bars
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Referencias a los elementos del layout
        val accesoImg: ImageView = findViewById(R.id.accesoImg)
        val accionBTN: Button = findViewById(R.id.accionBTN)
        val contrasena: EditText = findViewById(R.id.Contrasena)
        val usuario: EditText = findViewById(R.id.Usuario)

        // Acción del botón
        accionBTN.setOnClickListener {

            // Muestra un Toast con lo que escribiste en la contraseña
            Toast.makeText(
                this,
                "Usuario: ${usuario.text}, Contraseña: ${contrasena.text}",
                Toast.LENGTH_SHORT
            ).show()

            // Alterna visibilidad de la imagen
            if (accesoImg.visibility == View.VISIBLE) {
                accesoImg.visibility = View.GONE
                builder.setMessage("Imagen Oculta.")
            } else {
                accesoImg.visibility = View.VISIBLE
                builder.setMessage("Imagen Visible.")
            }

            // Mostrar AlertDialog
            val dialog: AlertDialog = builder.create()
            dialog.show()
        }
    }
}

