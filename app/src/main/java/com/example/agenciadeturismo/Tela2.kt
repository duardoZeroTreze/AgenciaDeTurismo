package com.example.agenciadeturismo

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.floatingactionbutton.FloatingActionButton

class Tela2 : AppCompatActivity() {
    private val dao = DestinoDaoImpl()
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_tela2)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val destino = findViewById<EditText>(R.id.edt_destino)
        val paisregiao = findViewById<EditText>(R.id.edt_paisregiao)
        val url = findViewById<EditText>(R.id.edt_url)
        val btnSalvar = findViewById<Button>(R.id.btn_salvar2)
        val clicavel2 = findViewById<TextView>(R.id.txt_clicavel2)

        btnSalvar.setOnClickListener{
            val destinoo = Destino(destino.text.toString(), paisregiao.text.toString(), url.text.toString())
            dao.postDestino(destinoo)
            Toast.makeText(this, "Cadastro OK", Toast.LENGTH_SHORT).show()
            destino.text.clear()
            paisregiao.text.clear()
            url.text.clear()
        }

        clicavel2.setOnClickListener{
            val intent = Intent(this, Tela3::class.java)
            startActivity(intent)
        }

    }
}