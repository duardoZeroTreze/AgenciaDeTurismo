package com.example.agenciadeturismo

interface DestinoDao {
    fun postDestino(destino: Destino)
    fun getDestinos(): MutableList<Destino>
}