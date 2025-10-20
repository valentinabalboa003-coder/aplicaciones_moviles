package com.example.test

import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.widget.ArrayAdapter
import android.widget.EditText
import android.widget.ListView
import androidx.appcompat.app.AppCompatActivity

class ListadoActivity : AppCompatActivity() {

    private lateinit var listado: ListView
    private lateinit var txtBuscar: EditText
    private val dao by lazy { UsuariosDao(this) }

    private lateinit var datos: List<Usuario>
    private lateinit var vista: MutableList<String>
    private lateinit var adapter: ArrayAdapter<String>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_listado)

        listado = findViewById(R.id.listaUsuarios)
        txtBuscar = findViewById(R.id.txtBuscar)

        cargar()
        listado.setOnItemClickListener { _, _, position, _ ->
            val id = datosFiltrados()[position].id
            startActivity(Intent(this, ModificarEliminarActivity::class.java).putExtra("id", id))
        }

        txtBuscar.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) { refrescarVista() }
            override fun afterTextChanged(s: Editable?) {}
        })
    }

    private fun normaliza(s: String) = s.lowercase()
        .replace("á","a").replace("é","e").replace("í","i")
        .replace("ó","o").replace("ú","u").replace("ñ","n")

    private fun datosFiltrados(): List<Usuario> {
        val q = normaliza(txtBuscar.text.toString())
        if (q.isEmpty()) return datos
        return datos.filter { normaliza("${it.nombre} ${it.apellido} ${it.email}").contains(q) }
    }

    private fun refrescarVista() {
        val lista = datosFiltrados().map { "${it.nombre} ${it.apellido} (${it.email})" }
        vista.clear(); vista.addAll(lista); adapter.notifyDataSetChanged()
    }

    private fun cargar() {
        datos = dao.listar()
        vista = datos.map { "${it.nombre} ${it.apellido} (${it.email})" }.toMutableList()
        adapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, vista)
        listado.adapter = adapter
    }

    override fun onResume() { super.onResume(); cargar(); refrescarVista() }
}
