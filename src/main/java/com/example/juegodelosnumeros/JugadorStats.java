package com.example.juegodelosnumeros;

public class JugadorStats {
    public int victorias;
    public int derrotas;

    public int getVictorias() {
        return victorias;
    }

    public void incrementarVictorias() {
        victorias++;
    }

    public int getDerrotas() {
        return derrotas;
    }

    public void incrementarDerrotas() {
        derrotas++;
    }
}
