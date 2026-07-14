package com.example.juegodelosnumeros;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class RankingManager {

    private static final List<Partida> ranking = new ArrayList<>();
    private static final Map<String, JugadorStats> jugadoresStats = new HashMap<>();
    public static void agregarPartida(Partida partida) {
        ranking.add(partida);

        JugadorStats stats = jugadoresStats.get(partida.getNombreJugador());
        if (stats == null) {
            stats = new JugadorStats();
            jugadoresStats.put(partida.getNombreJugador(), stats);
        }
    }

    public static JugadorStats getJugador(String nombreJugador) {
        JugadorStats stats = jugadoresStats.get(nombreJugador);
        if (stats == null) {
            stats = new JugadorStats();
            jugadoresStats.put(nombreJugador, stats);
        }
        return stats;
    }
    public static void registrarVictoria(String nombreJugador) {
        getJugador(nombreJugador).incrementarVictorias();
    }

    public static void registrarDerrota(String nombreJugador) {
        getJugador(nombreJugador).incrementarDerrotas();
    }
    public static List<Partida> obtenerRanking() {
        List<Partida> copia = new ArrayList<>(ranking);
        copia.sort((p1, p2) -> Integer.compare(p1.getIntentos(), p2.getIntentos()));
        return copia;
    }


    public static void limpiarRanking() {
        ranking.clear();
    }
}
