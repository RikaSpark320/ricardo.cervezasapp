package com.ricardocervezasapp

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.ricardocervezasapp.adapters.BeerAdapter
import com.ricardocervezasapp.api.BeerApiService
import com.ricardocervezasapp.api.RetrofitClient
import com.ricardocervezasapp.models.Beer
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class MainActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        recyclerView = findViewById(R.id.recyclerViewBeers)
        recyclerView.layoutManager = LinearLayoutManager(this)

        fetchBeers()
    }

    private fun fetchBeers() {
        val apiService = RetrofitClient.instance.create(BeerApiService::class.java)

        apiService.getAleBeers().enqueue(object : Callback<List<Beer>> {
            override fun onResponse(call: Call<List<Beer>>, response: Response<List<Beer>>) {
                if (response.isSuccessful && response.body() != null) {
                    val beers = response.body()!!
                    val adapter = BeerAdapter(beers)
                    recyclerView.adapter = adapter
                } else {
                    Toast.makeText(this@MainActivity, "Error en la respuesta", Toast.LENGTH_SHORT).show()
                }
            }

            override fun onFailure(call: Call<List<Beer>>, t: Throwable) {
                Toast.makeText(this@MainActivity, "Error de conexión", Toast.LENGTH_SHORT).show()
                Log.e("MainActivity", "Error: ${t.message}")
            }
        })
    }
}