package com.stuart.palma.cazarpatos

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class RankingAdapter(private val players: List<Player>)
    : RecyclerView.Adapter<RankingAdapter.ViewHolder>() {

    inner class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val nameTV: TextView = itemView.findViewById(R.id.tvPlayerName)
        val ducksTV: TextView = itemView.findViewById(R.id.tvDucksHunted)
        val medalIV: ImageView = itemView.findViewById(R.id.ivMedal)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int) =
        ViewHolder(LayoutInflater.from(parent.context)
            .inflate(R.layout.item_player, parent, false))

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val player = players[position]
        holder.nameTV.text = player.username
        holder.ducksTV.text = player.huntedDucks.toString()

        // Mostrar medallas solo para los primeros 3 lugares
        when (position) {
            0 -> {
                holder.medalIV.visibility = View.VISIBLE
                holder.medalIV.setImageResource(R.drawable.gold)
            }
            1 -> {
                holder.medalIV.visibility = View.VISIBLE
                holder.medalIV.setImageResource(R.drawable.silver)
            }
            2 -> {
                holder.medalIV.visibility = View.VISIBLE
                holder.medalIV.setImageResource(R.drawable.bronze)
            }
            else -> {
                holder.medalIV.visibility = View.GONE
            }
        }
    }

    override fun getItemCount() = players.size
}