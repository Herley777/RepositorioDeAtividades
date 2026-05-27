package com.example.repositorioatividades.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.repositorioatividades.R
import com.example.repositorioatividades.model.Atividade

class AtividadeAdapter(
    private val lista: ArrayList<Atividade>
) : RecyclerView.Adapter<AtividadeAdapter.ViewHolder>() {

    class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val titulo: TextView = itemView.findViewById(R.id.txtTitulo)
        val materia: TextView = itemView.findViewById(R.id.txtMateria)
        val prazo: TextView = itemView.findViewById(R.id.txtPrazo)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_atividade, parent, false)

        return ViewHolder(view)
    }

    override fun getItemCount(): Int = lista.size

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val atividade = lista[position]

        holder.titulo.text = atividade.titulo
        holder.materia.text = atividade.materia
        holder.prazo.text = atividade.prazo
    }
}