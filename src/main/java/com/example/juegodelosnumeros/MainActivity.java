package com.example.juegodelosnumeros;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText etNombre;
    boolean conRepeticion = true;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etNombre = findViewById(R.id.etNombre);
        RadioGroup rgModoRepeticion = findViewById(R.id.rgModoRepeticion);
        Button btnJugar = findViewById(R.id.btnJugar);
        Button btnRanking = findViewById(R.id.btnRanking);
        Button btnCerrar = findViewById(R.id.btnCerrar);

        rgModoRepeticion.setOnCheckedChangeListener((group, checkedId) -> {
            if (checkedId == R.id.rbConRepeticion) {
                conRepeticion = true;
            } else if (checkedId == R.id.rbSinRepeticion) {
                conRepeticion = false;
            }
        });

        btnJugar.setOnClickListener(v -> {
            String nombre = etNombre.getText().toString().trim();
            if (nombre.isEmpty()) {
                Toast.makeText(this, "Ingrese su nombre", Toast.LENGTH_SHORT).show();
            } else {
                Intent intent = new Intent(this, JuegoActivity.class);
                intent.putExtra("nombre", nombre);
                intent.putExtra("modo", conRepeticion);
                startActivity(intent);
            }
        });

        btnRanking.setOnClickListener(v -> startActivity(new Intent(this, RankingActivity.class)));

        btnCerrar.setOnClickListener(v -> finish());
    }
}


