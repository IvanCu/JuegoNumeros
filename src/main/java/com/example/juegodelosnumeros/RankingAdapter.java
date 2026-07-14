package com.example.juegodelosnumeros;

import android.content.Context;
import android.view.*;
import android.widget.*;
import java.util.List;
import com.example.juegodelosnumeros.RankingManager;

public class RankingAdapter extends ArrayAdapter<Partida> {

    private final Context context;
    private final List<Partida> partidas;

    public RankingAdapter(Context context, List<Partida> partidas) {
        super(context, 0, partidas);
        this.context = context;
        this.partidas = partidas;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        View itemView = convertView;
        if (itemView == null) {
            LayoutInflater inflater = LayoutInflater.from(context);
            itemView = inflater.inflate(R.layout.item_ranking, parent, false);
        }

        Partida partida = partidas.get(position);

        TextView tvTop = itemView.findViewById(R.id.tvTop);
        TextView tvNombre = itemView.findViewById(R.id.tvNombre);
        TextView tvModo = itemView.findViewById(R.id.tvModo);
        TextView tvIntentos = itemView.findViewById(R.id.tvIntentos);
        TextView tvNumero = itemView.findViewById(R.id.tvNumero);
        TextView tvVictorias = itemView.findViewById(R.id.tvVictorias);
        TextView tvDerrotas = itemView.findViewById(R.id.tvDerrotas);


        tvTop.setText(String.valueOf(position + 1));
        tvNombre.setText(partida.getNombreJugador());
        tvModo.setText(partida.getModoJuego());
        tvIntentos.setText(String.valueOf(partida.getIntentos()));
        tvNumero.setText(partida.getNumeroAdivinado());

        JugadorStats jugadorStats = RankingManager.getJugador(partida.getNombreJugador());
        tvVictorias.setText(String.valueOf(jugadorStats.getVictorias()));
        tvDerrotas.setText(String.valueOf(jugadorStats.getDerrotas()));

        return itemView;
    }
}

