package com.example.juegodelosnumeros;

public class Partida {

    private String nombreJugador;
    private String modoJuego; // "Con Repeticion" o "Sin Repeticion"
    private int intentos;
    private String numeroAdivinado;

    public Partida(String nombreJugador, String modoJuego, int intentos, String numeroAdivinado) {
        this.nombreJugador = nombreJugador;
        this.modoJuego = modoJuego;
        this.intentos = intentos;
        this.numeroAdivinado = numeroAdivinado;
    }

    public String getNombreJugador() {
        return nombreJugador;
    }

    public String getModoJuego() {
        return modoJuego;
    }

    public int getIntentos() {
        return intentos;
    }

    public String getNumeroAdivinado() {
        return numeroAdivinado;
    }

    @Override
    public String toString() {
        return nombreJugador + " | " + modoJuego + " | Intento: " + intentos + " | Nº: " + numeroAdivinado;
    }
}
