package com.example.test

import android.os.Bundle
import android.util.Patterns
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity
import cn.pedant.SweetAlert.SweetAlertDialog

class RegistroActivity : AppCompatActivity() {

    private lateinit var nombre: EditText
    private lateinit var apellido: EditText
    private lateinit var email: EditText
    private lateinit var clave: EditText
    private lateinit var clave2: EditText
    private lateinit var btnInsertar: Button
    private val dao by lazy { UsuariosDao(this) }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_registro)

        nombre = findViewById(R.id.btnNombre)
        apellido = findViewById(R.id.btonApellido)
        email = findViewById(R.id.btonEmail)
        clave = findViewById(R.id.btonClave)
        clave2 = findViewById(R.id.btonClave2)
        btnInsertar = findViewById(R.id.btnInsertar)

        btnInsertar.setOnClickListener { guardar() }
    }

    private fun guardar() {
        val nom = nombre.text.toString().trim()
        val ape = apellido.text.toString().trim()
        val mail = email.text.toString().trim()
        val pass = clave.text.toString()
        val pass2 = clave2.text.toString()

        fun alerta(tipo: Int, t: String, c: String, end: (() -> Unit)? = null) =
            SweetAlertDialog(this, tipo).setTitleText(t).setContentText(c)
                .setConfirmClickListener { d -> d.dismissWithAnimation(); end?.invoke() }.show()

        if (nom.isEmpty() || ape.isEmpty() || mail.isEmpty() || pass.isEmpty() || pass2.isEmpty())
            return alerta(SweetAlertDialog.ERROR_TYPE, "Campos vacíos", "Completa todos los campos")

        if (!nom.matches(Regex("^[A-Za-zÁÉÍÓÚáéíóúÑñ ]{2,}$")))
            return alerta(SweetAlertDialog.ERROR_TYPE, "Nombre inválido", "Solo letras y espacios")

        if (!ape.matches(Regex("^[A-Za-zÁÉÍÓÚáéíóúÑñ ]{2,}$")))
            return alerta(SweetAlertDialog.ERROR_TYPE, "Apellido inválido", "Solo letras y espacios")

        if (!Patterns.EMAIL_ADDRESS.matcher(mail).matches())
            return alerta(SweetAlertDialog.ERROR_TYPE, "Email inválido", "Revisa el formato")

        if (pass.length < 8)
            return alerta(SweetAlertDialog.ERROR_TYPE, "Clave débil", "Mínimo 8 caracteres")

        if (pass != pass2)
            return alerta(SweetAlertDialog.ERROR_TYPE, "No coinciden", "Repite la clave correctamente")

        if (dao.emailExiste(mail))
            return alerta(SweetAlertDialog.ERROR_TYPE, "Duplicado", "Ese email ya está registrado")

        val id = dao.insertar(nom, ape, mail, pass)
        if (id > 0)
            alerta(SweetAlertDialog.SUCCESS_TYPE, "¡Registrado!", "Ahora puedes iniciar sesión") { finish() }
        else
            alerta(SweetAlertDialog.ERROR_TYPE, "Error", "No se pudo guardar")
    }
}
