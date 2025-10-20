package com.example.test

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat


private lateinit var btnCrudUsuarios: Button
private lateinit var btnDatosSensores: Button
private lateinit var btnEquipoDesarrollo: Button

class PrincipalActivity : AppCompatActivity() {
    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_principal)


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }


        btnCrudUsuarios = findViewById(R.id.btnCrudUsuarios)
        btnDatosSensores = findViewById(R.id.btnDatosSensores)
        btnEquipoDesarrollo = findViewById(R.id.btnEquipoDesarrollo)


        btnCrudUsuarios.setOnClickListener {
            val crud = Intent(this, CRUDUsuariosActivity::class.java)
            startActivity(crud)
        }


        btnDatosSensores.setOnClickListener {
            val datos = Intent(this, SweetAlert::class.java)
            startActivity(datos)
        }


        btnEquipoDesarrollo.setOnClickListener {
            val equipo = Intent(this, SweetAlert::class.java)
            startActivity(equipo)
        }
    }
}
