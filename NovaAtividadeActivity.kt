package com.example.repositorioatividades

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.repositorioatividades.database.DatabaseHelper
import com.example.repositorioatividades.model.Atividade

class NovaAtividadeActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_nova_atividade)

        val edtTitulo = findViewById<EditText>(R.id.edtTitulo)
        val edtDescricao = findViewById<EditText>(R.id.edtDescricao)
        val edtMateria = findViewById<EditText>(R.id.edtMateria)
        val edtPrazo = findViewById<EditText>(R.id.edtPrazo)
        val btnSalvar = findViewById<Button>(R.id.btnSalvar)

        val db = DatabaseHelper(this)

        btnSalvar.setOnClickListener {

            val atividade = Atividade(
                titulo = edtTitulo.text.toString(),
                descricao = edtDescricao.text.toString(),
                materia = edtMateria.text.toString(),
                prazo = edtPrazo.text.toString()
            )

            if (db.inserir(atividade)) {
                Toast.makeText(this, "Atividade salva!", Toast.LENGTH_SHORT).show()
                finish()
            } else {
                Toast.makeText(this, "Erro ao salvar", Toast.LENGTH_SHORT).show()
            }
        }
    }
}