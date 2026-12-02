package com.example.att1_ppdm

import android.content.Intent
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.ListView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val listView = findViewById<ListView>(R.id.listViewNomes)

        val nomes = arrayOf("Ana Silva", "Bruno Costa", "Carlos Souza", "Diana Lima", "Eduardo Rocha")
        val detalhes = arrayOf(
            "Idade: 25 anos\nProfissão: Engenheira de Software",
            "Idade: 30 anos\nProfissão: Designer Gráfico",
            "Idade: 28 anos\nProfissão: Analista de Dados",
            "Idade: 22 anos\nProfissão: Estudante de Medicina",
            "Idade: 35 anos\nProfissão: Professor"
        )

        val adapter = ArrayAdapter(
            this,
            android.R.layout.simple_list_item_1,
            nomes
        )
        listView.adapter = adapter

        listView.setOnItemClickListener { _, _, position, _ ->
            val intent = Intent(this, DetalhesActivity::class.java)
            intent.putExtra("NOME", nomes[position])
            intent.putExtra("DETALHE", detalhes[position])
            startActivity(intent)
        }
    }
}