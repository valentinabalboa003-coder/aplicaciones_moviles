package com.example.test

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity
import cn.pedant.SweetAlert.SweetAlertDialog

class ModificarEliminarActivity : AppCompatActivity() {

    private lateinit var txtId: EditText
    private lateinit var txtNombreMod: EditText
    private lateinit var txtApellidoMod: EditText
    private lateinit var btnModificar: Button
    private lateinit var btnEliminar: Button
    private val dao by lazy { UsuariosDao(this) }
    private var idUsuario = -1L

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_modificar_eliminar)

        txtId = findViewById(R.id.txtId)
        txtNombreMod = findViewById(R.id.txtNombreMod)
        txtApellidoMod = findViewById(R.id.txtApellidoMod)
        btnModificar = findViewById(R.id.btnModificar)
        btnEliminar = findViewById(R.id.btnEliminar)

        idUsuario = intent.getLongExtra("id", -1L)
        if (idUsuario != -1L) {
            dao.buscarPorId(idUsuario)?.let {
                txtId.setText(it.id.toString())
                txtNombreMod.setText(it.nombre)
                txtApellidoMod.setText(it.apellido)
            }
        }

        btnModificar.setOnClickListener { modificar() }
        btnEliminar.setOnClickListener { confirmarEliminar() }
    }

    private fun modificar() {
        val nom = txtNombreMod.text.toString().trim()
        val ape = txtApellidoMod.text.toString().trim()
        if (nom.isEmpty() || ape.isEmpty()) {
            SweetAlertDialog(this, SweetAlertDialog.ERROR_TYPE)
                .setTitleText("Campos vacíos").setContentText("Nombre y apellido son obligatorios").show()
            return
        }
        val filas = dao.actualizar(idUsuario, nom, ape)
        if (filas > 0)
            SweetAlertDialog(this, SweetAlertDialog.SUCCESS_TYPE)
                .setTitleText("Actualizado").setContentText("Se guardaron los cambios")
                .setConfirmClickListener { d -> d.dismissWithAnimation(); finish() }.show()
        else
            SweetAlertDialog(this, SweetAlertDialog.ERROR_TYPE)
                .setTitleText("Sin cambios").setContentText("No se pudo actualizar").show()
    }

    private fun confirmarEliminar() {
        SweetAlertDialog(this, SweetAlertDialog.WARNING_TYPE)
            .setTitleText("¿Eliminar?").setContentText("Esta acción no se puede deshacer")
            .setConfirmText("Sí, eliminar").setCancelText("Cancelar")
            .setConfirmClickListener { d -> d.dismissWithAnimation(); eliminar() }.show()
    }

    private fun eliminar() {
        val filas = dao.eliminar(idUsuario)
        if (filas > 0)
            SweetAlertDialog(this, SweetAlertDialog.SUCCESS_TYPE)
                .setTitleText("Eliminado").setContentText("Usuario eliminado")
                .setConfirmClickListener { d -> d.dismissWithAnimation(); finish() }.show()
        else
            SweetAlertDialog(this, SweetAlertDialog.ERROR_TYPE)
                .setTitleText("Error").setContentText("No se pudo eliminar").show()
    }
}
