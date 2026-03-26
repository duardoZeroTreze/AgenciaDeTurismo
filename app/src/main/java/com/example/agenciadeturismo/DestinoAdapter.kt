package com.example.agenciadeturismo

import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class DestinoAdapter (private val destinos: MutableList<Destino>):
    RecyclerView.Adapter<DestinoAdapter.ViewHolder>()
{
    class ViewHolder (itemView: View):
        RecyclerView.ViewHolder(itemView){
        val txvDestino: TextView =
            itemView.findViewById(R.id.txv_destino)
        val txvPaisRegiao: TextView =
            itemView.findViewById(R.id.txv_paisregiao)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): DestinoAdapter.ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_destino, parent, false)
        return ViewHolder(view)
    }


    override fun onBindViewHolder(holder: DestinoAdapter.ViewHolder, position: Int) {
        val destino = destinos[ position ]
        holder.txvDestino.text = destino.nome
        holder.txvPaisRegiao.text = destino.paisregiao

        val btnExplorar = holder.itemView.findViewById<Button>(R.id.btn_Explorarr)

        btnExplorar.setOnClickListener {
            val intent = Intent(holder.itemView.context, Tela4::class.java)
            intent.putExtra("URL", destino.url)
            holder.itemView.context.startActivity(intent)
        }

        val btnExcluir = holder.itemView.findViewById<Button>(R.id.btn_Excluir)

        btnExcluir.setOnClickListener{
             destinos.removeAt(position)
        }
    }

    override fun getItemCount(): Int {
        return destinos.size
    }
}