package com.stuart.palma.cazarpatos

import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.RecyclerView
import androidx.recyclerview.widget.LinearLayoutManager
import com.google.firebase.Firebase
import com.google.firebase.firestore.firestore
import com.google.firebase.firestore.Query

class RankingActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_ranking)
        consultarPuntajeJugadores()
    }

    fun consultarPuntajeJugadores(){
        val db = Firebase.firestore
        db.collection("ranking")
            .orderBy("huntedDucks", Query.Direction.DESCENDING)
            .limit(5)
            .get()
            .addOnSuccessListener { result ->
                Log.d(EXTRA_LOGIN, "Success getting documents")
                var jugadores = ArrayList<Player>()
                for (document in result) {
                    val jugador = document.toObject(Player::class.java)
                    jugadores.add(jugador)
                }

                Log.d(EXTRA_LOGIN, "Jugadores obtenidos: ${jugadores.size}")

                val recyclerViewRanking: RecyclerView = findViewById(R.id.recyclerViewRanking)
                recyclerViewRanking.layoutManager = LinearLayoutManager(this)
                recyclerViewRanking.adapter = RankingAdapter(jugadores)
                recyclerViewRanking.setHasFixedSize(true)
            }
            .addOnFailureListener { exception ->
                Log.w(EXTRA_LOGIN, "Error getting documents.", exception)
                Toast.makeText(this, "Error al obtener datos de jugadores", Toast.LENGTH_LONG)
                    .show()
            }
    }
}