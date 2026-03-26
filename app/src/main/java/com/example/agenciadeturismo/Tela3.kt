package com.example.agenciadeturismo

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.floatingactionbutton.FloatingActionButton

class Tela3 : AppCompatActivity() {
    private val dao = DestinoDaoImpl()
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_tela3)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val rvdestinos = findViewById<RecyclerView>(R.id.rv_destinos)
        val destinoss = dao.getDestinos()
        val fabVoltar = findViewById<FloatingActionButton>(R.id.fab_retornar)

        fabVoltar.setOnClickListener{
            finish()
        }

        rvdestinos.layoutManager = LinearLayoutManager(this)
        rvdestinos.adapter = DestinoAdapter(destinoss)
    }
}