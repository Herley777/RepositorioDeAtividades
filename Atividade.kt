package com.example.repositorioatividades.model

data class Atividade(
    var id: Int = 0,
    var titulo: String,
    var descricao: String,
    var materia: String,
    var prazo: String
)