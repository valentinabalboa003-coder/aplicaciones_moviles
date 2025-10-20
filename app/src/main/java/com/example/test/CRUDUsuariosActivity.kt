package com.example.test

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat

class CRUDUsuariosActivity : AppCompatActivity() {

    private lateinit var btnRegistrarUsuario: Button
    private lateinit var btnListarUsuario: Button
    private lateinit var btnModificarEliminar: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_crud_usuarios)

        btnRegistrarUsuario = findViewById(R.id.btn_registrarUsuario)
        btnListarUsuario = findViewById(R.id.btn_listarUsuario)
        btnModificarEliminar = findViewById(R.id.btn_modificarEliminar)

        // (opcional) estilo del botón naranja
        btnModificarEliminar.setTextColor(ContextCompat.getColor(this, android.R.color.white))

        btnRegistrarUsuario.setOnClickListener {
            startActivity(Intent(this, RegistroActivity::class.java))
        }
        btnListarUsuario.setOnClickListener {
            startActivity(Intent(this, ListadoActivity::class.java))
        }
        btnModificarEliminar.setOnClickListener {
            startActivity(Intent(this, ModificarEliminarActivity::class.java))
        }
    }
}
