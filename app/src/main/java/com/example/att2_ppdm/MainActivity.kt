package com.example.att2_ppdm

import android.content.Intent
import android.os.Bundle
import android.widget.ListView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val listView = findViewById<ListView>(R.id.listViewPlanetas)

        val nomes = arrayOf(
            "Mercúrio", "Vênus", "Terra", "Marte",
            "Júpiter", "Saturno", "Urano", "Netuno", "Sol"
        )

        val imagens = intArrayOf(
            R.drawable.mercury, R.drawable.venus, R.drawable.earth, R.drawable.mars,
            R.drawable.jupter, R.drawable.saturn, R.drawable.uranus, R.drawable.neptune,
            R.drawable.sun
        )

        val descricoes = arrayOf(
            "Menor planeta do Sistema Solar e o mais próximo do Sol.",
            "Segundo planeta a partir do Sol, possui a atmosfera mais quente.",
            "Nosso lar, o único planeta conhecido com vida.",
            "Conhecido como o Planeta Vermelho devido ao óxido de ferro.",
            "O maior planeta do Sistema Solar, um gigante gasoso.",
            "Famoso pelo seu complexo sistema de anéis.",
            "Gigante de gelo com inclinação axial extrema.",
            "O planeta mais distante do Sol, conhecido pelos ventos supersônicos.",
            "A estrela central do nosso Sistema Solar."
        )

        val adapter = PlanetaAdapter(this, nomes, imagens)
        listView.adapter = adapter

        listView.setOnItemClickListener { _, _, position, _ ->
            val intent = Intent(this, PlanetaDetalhesActivity::class.java)
            intent.putExtra("NOME", nomes[position])
            intent.putExtra("IMAGEM", imagens[position])
            intent.putExtra("DESCRICAO", descricoes[position])
            startActivity(intent)
        }
    }
}