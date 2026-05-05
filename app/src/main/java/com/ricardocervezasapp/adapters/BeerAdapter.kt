package com.ricardocervezasapp.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.ricardocervezasapp.R
import com.ricardocervezasapp.models.Beer

class BeerAdapter(private val beers: List<Beer>) : RecyclerView.Adapter<BeerAdapter.BeerViewHolder>() {

    class BeerViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val imgBeer: ImageView = itemView.findViewById(R.id.imgBeer)
        val tvBeerName: TextView = itemView.findViewById(R.id.tvBeerName)
        val tvBeerPrice: TextView = itemView.findViewById(R.id.tvBeerPrice)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): BeerViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_beer, parent, false)
        return BeerViewHolder(view)
    }

    override fun onBindViewHolder(holder: BeerViewHolder, position: Int) {
        val beer = beers[position]
        
        holder.tvBeerName.text = beer.name
        holder.tvBeerPrice.text = "Precio: ${beer.price}"

        Glide.with(holder.itemView.context)
            .load(beer.image)
            .into(holder.imgBeer)
    }

    override fun getItemCount(): Int {
        return beers.size
    }
}