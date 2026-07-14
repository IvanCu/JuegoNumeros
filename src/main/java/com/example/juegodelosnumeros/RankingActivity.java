package com.example.juegodelosnumeros;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import android.widget.RadioButton;

import androidx.appcompat.app.AppCompatActivity;
import com.example.juegodelosnumeros.RankingAdapter;


import java.util.List;
import java.util.stream.Collectors;

public class RankingActivity extends AppCompatActivity {

    ListView listView;
    Button btnVolver;
    RadioButton rbGeneral, rbConRepeticion, rbSinRepeticion;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ranking);

        listView = findViewById(R.id.listView);
        btnVolver = findViewById(R.id.btnVolver);

        rbGeneral = findViewById(R.id.rbGeneral);
        rbConRepeticion = findViewById(R.id.rbConRepeticion);
        rbSinRepeticion = findViewById(R.id.rbSinRepeticion);

        actualizarRanking("TODOS");

        btnVolver.setOnClickListener(v -> finish());
        rbGeneral.setOnClickListener(v -> actualizarRanking("TODOS"));
        rbConRepeticion.setOnClickListener(v -> actualizarRanking("Con repetición"));
        rbSinRepeticion.setOnClickListener(v -> actualizarRanking("Sin repetición"));

    }

    private void actualizarRanking(String filtroModo) {
        List<Partida> todas = RankingManager.obtenerRanking();
        List<Partida> filtradas;

        if (filtroModo.equals("TODOS")) {
            filtradas = todas;
        } else {
            filtradas = todas.stream()
                    .filter(p -> p.getModoJuego().equals(filtroModo))
                    .collect(Collectors.toList());
        }

        RankingAdapter adapter = new RankingAdapter(this, filtradas);
        listView.setAdapter(adapter);
    }


}
