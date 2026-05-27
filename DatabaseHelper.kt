package com.example.repositorioatividades.database

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper
import com.example.repositorioatividades.model.Atividade

class DatabaseHelper(context: Context) :
    SQLiteOpenHelper(context, "atividades.db", null, 1) {

    override fun onCreate(db: SQLiteDatabase) {
        db.execSQL(
            "CREATE TABLE atividades (" +
                    "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                    "titulo TEXT," +
                    "descricao TEXT," +
                    "materia TEXT," +
                    "prazo TEXT)"
        )
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        db.execSQL("DROP TABLE IF EXISTS atividades")
        onCreate(db)
    }

    fun inserir(atividade: Atividade): Boolean {
        val db = writableDatabase

        val values = ContentValues().apply {
            put("titulo", atividade.titulo)
            put("descricao", atividade.descricao)
            put("materia", atividade.materia)
            put("prazo", atividade.prazo)
        }

        return db.insert("atividades", null, values) != -1L
    }

    fun listar(): ArrayList<Atividade> {
        val lista = ArrayList<Atividade>()
        val db = readableDatabase
        val cursor = db.rawQuery("SELECT * FROM atividades", null)

        if (cursor.moveToFirst()) {
            do {
                lista.add(
                    Atividade(
                        cursor.getInt(0),
                        cursor.getString(1),
                        cursor.getString(2),
                        cursor.getString(3),
                        cursor.getString(4)
                    )
                )
            } while (cursor.moveToNext())
        }

        cursor.close()
        return lista
    }
}