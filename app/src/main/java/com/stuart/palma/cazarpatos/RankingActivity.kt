package com.stuart.palma.cazarpatos

import Database.RankingPlayerDBHelper
import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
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

        // Eliminar datos previos y probar CRUD
        RankingPlayerDBHelper(this).deleteAllRanking()
        RankingPlayerDBHelper(this).insertRanking(Player("Jugador1", 10))
        val hunted = RankingPlayerDBHelper(this).readDucksHuntedByPlayer("Jugador1")
        RankingPlayerDBHelper(this).updateRanking(Player("Jugador1", 5))
        RankingPlayerDBHelper(this).deleteRanking("Jugador1")

        // Grabar datos de prueba
        val jugadores = arrayListOf(
            Player("Stuart.Palma", 10),
            Player("Jugador2", 6),
            Player("Jugador3", 3),
            Player("Jugador4", 9)
        ).sortedByDescending { it.huntedDucks }
        jugadores.forEach { RankingPlayerDBHelper(this).insertRanking(it) }

        // Mostrar en RecyclerView
        val lista = RankingPlayerDBHelper(this).readAllRanking()
        val recyclerView: RecyclerView = findViewById(R.id.recyclerViewRanking)
        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = RankingAdapter(lista)
        recyclerView.setHasFixedSize(true)
    }
    fun consultarPuntajeJugadores(){
        val db = Firebase.firestore
        db.collection("ranking")
            .orderBy("huntedDucks", Query.Direction.DESCENDING)
            .get()
            .addOnSuccessListener { result ->
                Log.d(EXTRA_LOGIN, "Success getting documents")
                var jugadores = ArrayList<Player>()
                for (document in result) {
                    val jugador = document.toObject(Player::class.java)
                    //val jugador = document.toObject<Player>()
                    jugadores.add(jugador)
                }
                //Poblar en RecyclerView información usando mi adaptador
                val recyclerViewRanking: RecyclerView = findViewById(R.id.recyclerViewRanking);
                recyclerViewRanking.layoutManager = LinearLayoutManager(this);
                recyclerViewRanking.adapter = RankingAdapter(jugadores);
                recyclerViewRanking.setHasFixedSize(true);
            }
            .addOnFailureListener { exception ->
                Log.w(EXTRA_LOGIN, "Error getting documents.", exception)
                Toast.makeText(this, "Error al obtener datos de jugadores", Toast.LENGTH_LONG)
                    .show()
            }

    }


}

