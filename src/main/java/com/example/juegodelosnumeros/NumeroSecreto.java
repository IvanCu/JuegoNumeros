package com.example.juegodelosnumeros;

import java.util.*;

public class NumeroSecreto {

    private String numero;

    public NumeroSecreto(boolean repetidos) {
        generarNumero(repetidos);
    }

    private void generarNumero(boolean repetidos) {
        Random rand = new Random();
        Set<Integer> usados = new HashSet<>();
        StringBuilder sb = new StringBuilder();
        while (sb.length() < 4) {
            int dig = rand.nextInt(10);
            if (!repetidos && usados.contains(dig)) continue;
            sb.append(dig);
            usados.add(dig);
        }
        numero = sb.toString();
    }

    public String getNumero() {
        return numero;
    }

    public int[] comparar(String ingreso) {
        int bien = 0;
        int regular = 0;

        for (int i = 0; i < 4; i++) {
            char c = ingreso.charAt(i);
            if (c == numero.charAt(i)) {
                bien++;
            } else if (numero.contains(String.valueOf(c))) {
                regular++;
            }
        }

        int mal = 4 - bien - regular;
        return new int[]{bien, regular, mal};
    }

}
