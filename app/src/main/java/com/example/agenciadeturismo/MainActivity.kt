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

class MainActivity : AppCompatActivity() {
    private val nomeCorreto = "123"
    private val senhaCorreta = "1234"
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val nome = findViewById<EditText>(R.id.edt_nome)
        val senha = findViewById<EditText>(R.id.edt_senhaa)
        val btnEntrar = findViewById<Button>(R.id.btn_entrar)
        val clicavel = findViewById<TextView>(R.id.lb_clicavel1)

        val intent = Intent(this, Tela2::class.java)
        btnEntrar.setOnClickListener{
            if (nome.text.toString() != nomeCorreto && senha.text.toString() != senhaCorreta) {
                Toast.makeText(this, "Senha ou Usuário inválido.", Toast.LENGTH_SHORT).show()
            } else
                startActivity(intent)
        }

        clicavel.setOnClickListener{
            startActivity(intent)
        }
    }




}