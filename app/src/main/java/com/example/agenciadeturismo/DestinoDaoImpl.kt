package com.example.agenciadeturismo

class DestinoDaoImpl : DestinoDao {
    companion object {
        private val destinos = mutableListOf<Destino>()
    }

    override fun postDestino(destino: Destino) {
        destinos.add(destino)
    }

    override fun getDestinos(): MutableList<Destino> {
        return destinos
    }
}