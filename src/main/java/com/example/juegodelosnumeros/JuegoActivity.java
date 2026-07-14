package com.example.juegodelosnumeros;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.Gravity;
import android.view.View;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import java.util.HashSet;
import java.util.Set;
import com.example.juegodelosnumeros.RankingActivity;

public class JuegoActivity extends AppCompatActivity {

    TextView tvNumero;
    EditText etNumero;
    Button btnEnviar, btnOtraVez, btnFinalizar;
    TableLayout tableLayout;

    String nombreJugador;
    boolean modoRepeticion;

    NumeroSecreto numeroSecreto;
    int intentos;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_juego);

        tvNumero = findViewById(R.id.tvNumero);
        etNumero = findViewById(R.id.etNumero);
        btnEnviar = findViewById(R.id.btnEnviar);
        btnOtraVez = findViewById(R.id.btnOtraVez);
        btnFinalizar = findViewById(R.id.btnFinalizar);
        tableLayout = findViewById(R.id.tableLayout);

        nombreJugador = getIntent().getStringExtra("nombre");
        modoRepeticion = getIntent().getBooleanExtra("modo", true);

        numeroSecreto = new NumeroSecreto(modoRepeticion);
        intentos = 0;

        agregarEncabezadoTabla();

        btnEnviar.setOnClickListener(v -> {
            String input = etNumero.getText().toString();
            if (input.length() != 4) {
                Toast.makeText(this, "Ingrese 4 cifras", Toast.LENGTH_SHORT).show();
                return;
            }
            if (!modoRepeticion && tieneRepetidos(input)) {
                Toast.makeText(this, "No se permiten cifras repetidas", Toast.LENGTH_SHORT).show();
                return;
            }

            intentos++;
            int[] resultadoArray = numeroSecreto.comparar(input);
            int bien = resultadoArray[0];
            int regular = resultadoArray[1];
            int mal = resultadoArray[2];

            agregarFila(intentos, input, bien, regular, mal);

            boolean gano = false;

            if (bien == 4) {
                gano = true;
                tvNumero.setText("Número " + numeroSecreto.getNumero());
                Toast.makeText(this, "¡Ganaste en " + intentos + " intentos!", Toast.LENGTH_LONG).show();
                String modoTexto = modoRepeticion ? "Con repetición" : "Sin repetición";
                Partida partida = new Partida(nombreJugador, modoTexto, intentos, numeroSecreto.getNumero());
                RankingManager.agregarPartida(partida);
                btnEnviar.setEnabled(false);
            } else if (intentos >= 10) {
                tvNumero.setText("Número " + numeroSecreto.getNumero());
                Toast.makeText(this, "Perdiste, se acabaron los intentos", Toast.LENGTH_LONG).show();
                btnEnviar.setEnabled(false);
            }

            if (gano) {
                RankingManager.registrarVictoria(nombreJugador);
            } else if (intentos >= 10) {
                RankingManager.registrarDerrota(nombreJugador);
            }

            etNumero.setText("");
        });

        btnOtraVez.setOnClickListener(v -> {
            Intent intent = new Intent(this, JuegoActivity.class);
            intent.putExtra("nombre", nombreJugador);
            intent.putExtra("modo", modoRepeticion);
            startActivity(intent);
            finish();
        });

        btnFinalizar.setOnClickListener(v -> {
            startActivity(new Intent(this, MainActivity.class));
            finish();
        });
        //Para testing
        //tvNumero.setText("Número " + numeroSecreto.getNumero());

    }

    private void agregarEncabezadoTabla() {
        TableRow header = new TableRow(this);

        TextView tvH1 = new TextView(this);
        tvH1.setText("Int");
        tvH1.setPadding(8, 8, 8, 8);
        tvH1.setTextSize(18);
        tvH1.setTypeface(null, android.graphics.Typeface.BOLD);
        tvH1.setGravity(Gravity.CENTER);

        TextView tvH2 = new TextView(this);
        tvH2.setText("Nro");
        tvH2.setPadding(8, 8, 8, 8);
        tvH2.setTextSize(18);
        tvH2.setTypeface(null, android.graphics.Typeface.BOLD);
        tvH2.setGravity(Gravity.CENTER);

        TextView tvH3 = new TextView(this);
        tvH3.setText("Resultado");
        tvH3.setPadding(8, 8, 8, 8);
        tvH3.setTextSize(18);
        tvH3.setTypeface(null, android.graphics.Typeface.BOLD);
        tvH3.setGravity(Gravity.CENTER);

        header.addView(tvH1);
        header.addView(tvH2);
        header.addView(tvH3);

        tableLayout.addView(header);
    }

    private void agregarFila(int intento, String numero, int b, int r, int m) {
        TableRow row = new TableRow(this);

        TextView tvIntento = new TextView(this);
        tvIntento.setText(String.valueOf(intento));
        tvIntento.setGravity(Gravity.CENTER);
        tvIntento.setTextSize(16);

        TextView tvNumero = new TextView(this);
        tvNumero.setText(numero);
        tvNumero.setGravity(Gravity.CENTER);
        tvNumero.setTextSize(16);

        TextView tvResultado = new TextView(this);
        SpannableString spannable = new SpannableString(b + "B " + r + "R " + m + "M");

        spannable.setSpan(new ForegroundColorSpan(Color.parseColor("#4CAF50")), 0, String.valueOf(b).length() + 1, Spannable.SPAN_EXCLUSIVE_EXCLUSIVE); // Verde
        spannable.setSpan(new ForegroundColorSpan(Color.parseColor("#FF9800")), String.valueOf(b).length() + 2, String.valueOf(b).length() + 2 + String.valueOf(r).length() + 1, Spannable.SPAN_EXCLUSIVE_EXCLUSIVE); // Naranja
        spannable.setSpan(new ForegroundColorSpan(Color.parseColor("#F44336")), spannable.length() - (String.valueOf(m).length() + 1), spannable.length(), Spannable.SPAN_EXCLUSIVE_EXCLUSIVE); // Rojo

        tvResultado.setText(spannable);
        tvResultado.setGravity(Gravity.CENTER);
        tvResultado.setTextSize(16);

        row.addView(tvIntento);
        row.addView(tvNumero);
        row.addView(tvResultado);

        tableLayout.addView(row);
    }

    private boolean tieneRepetidos(String numero) {
        Set<Character> digitos = new HashSet<>();
        for (char c : numero.toCharArray()) {
            if (!digitos.add(c)) {
                return true;
            }
        }
        return false;
    }


}