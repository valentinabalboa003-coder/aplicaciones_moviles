package com.example.test

import android.content.ContentValues

class UsuariosDao(private val ctx: android.content.Context) {
    private val helper = DbHelper(ctx)

    fun insertar(nombre: String, apellido: String, email: String, clave: String): Long {
        val db = helper.writableDatabase
        val cv = ContentValues().apply {
            put("nombre", nombre); put("apellido", apellido)
            put("email", email); put("clave", clave)
        }
        val id = db.insert("usuarios", null, cv)
        db.close(); return id
    }

    fun emailExiste(email: String): Boolean {
        val db = helper.readableDatabase
        val c = db.rawQuery("SELECT 1 FROM usuarios WHERE email=? LIMIT 1", arrayOf(email))
        val ok = c.moveToFirst(); c.close(); db.close(); return ok
    }

    fun listar(): List<Usuario> {
        val db = helper.readableDatabase
        val c = db.rawQuery("SELECT id,nombre,apellido,email,clave FROM usuarios ORDER BY nombre, apellido", null)
        val lista = mutableListOf<Usuario>()
        while (c.moveToNext())
            lista.add(Usuario(c.getLong(0), c.getString(1), c.getString(2), c.getString(3), c.getString(4)))
        c.close(); db.close(); return lista
    }

    fun buscarPorId(id: Long): Usuario? {
        val db = helper.readableDatabase
        val c = db.rawQuery("SELECT id,nombre,apellido,email,clave FROM usuarios WHERE id=?", arrayOf(id.toString()))
        val u = if (c.moveToFirst()) Usuario(c.getLong(0), c.getString(1), c.getString(2), c.getString(3), c.getString(4)) else null
        c.close(); db.close(); return u
    }

    fun actualizar(id: Long, nombre: String, apellido: String): Int {
        val db = helper.writableDatabase
        val cv = ContentValues().apply { put("nombre", nombre); put("apellido", apellido) }
        val filas = db.update("usuarios", cv, "id=?", arrayOf(id.toString()))
        db.close(); return filas
    }

    fun eliminar(id: Long): Int {
        val db = helper.writableDatabase
        val filas = db.delete("usuarios", "id=?", arrayOf(id.toString()))
        db.close(); return filas
    }
}
