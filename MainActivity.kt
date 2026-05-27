package com.example.repositorioatividades

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.repositorioatividades.adapter.AtividadeAdapter
import com.example.repositorioatividades.database.DatabaseHelper

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val recyclerView = findViewById<RecyclerView>(R.id.recyclerView)
        val btnNova = findViewById<Button>(R.id.btnNova)

        val db = DatabaseHelper(this)

        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = AtividadeAdapter(db.listar())

        btnNova.setOnClickListener {
            startActivity(Intent(this, NovaAtividadeActivity::class.java))
        }
    }

    override fun onResume() {
        super.onResume()

        val recyclerView = findViewById<RecyclerView>(R.id.recyclerView)
        val db = DatabaseHelper(this)

        recyclerView.adapter = AtividadeAdapter(db.listar())
    }
}