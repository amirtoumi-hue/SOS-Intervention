
package com.example.sosintervention;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Paint;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import java.util.ArrayList;

public class ExpertAdapter extends ArrayAdapter<Expert> {

    private Context context;
    private ArrayList<Expert> experts;
    private ArrayList<Expert> expertsFiltres;

    // 1. Constructeur
    public ExpertAdapter(Context context, ArrayList<Expert> experts) {
        super(context, 0, experts);

        this.context = context;
        this.experts = new ArrayList<>(experts);
        this.expertsFiltres = new ArrayList<>(experts);
    }

    // 2. Mise à jour du filtre sans créer un nouvel Adapter
    public void filtrer(boolean disponiblesSeulement) {

        expertsFiltres.clear();

        for (Expert expert : experts) {
            if (!disponiblesSeulement || expert.isEstDisponible()) {
                expertsFiltres.add(expert);
            }
        }

        notifyDataSetChanged();
    }

    // 3. Nombre d'experts affichés
    @Override
    public int getCount() {
        return expertsFiltres.size();
    }

    // 4. Récupérer un expert
    @Override
    public Expert getItem(int position) {
        return expertsFiltres.get(position);
    }

    // 5. Affichage de chaque ligne
    @Override
    public View getView(int position, View convertView, ViewGroup parent) {

        if (convertView == null) {
            convertView = LayoutInflater.from(context)
                    .inflate(R.layout.item_expert, parent, false);
        }

        Expert expert = getItem(position);

        ImageView imgIcone = convertView.findViewById(R.id.imgIcone);
        TextView txtNom = convertView.findViewById(R.id.txtNom);
        TextView txtSpecialite = convertView.findViewById(R.id.txtSpecialite);
        TextView txtTarif = convertView.findViewById(R.id.txtTarif);
        TextView txtDisponibilite = convertView.findViewById(R.id.txtDisponibilite);

        imgIcone.setImageResource(expert.getIconeResId());

        txtNom.setText(expert.getNom());
        txtSpecialite.setText(expert.getSpecialite());
        txtTarif.setText(expert.getTarifHoraire() + " DT/h");

        if (expert.isEstDisponible()) {
            txtDisponibilite.setText("● Disponible");
            txtDisponibilite.setTextColor(Color.GREEN);
        } else {
            txtDisponibilite.setText("● Indisponible");
            txtDisponibilite.setTextColor(Color.RED);
        }

        // 6. Règle conditionnelle du tarif
        if (!expert.isEstDisponible() && expert.getTarifHoraire() > 50) {

            convertView.setBackgroundColor(Color.LTGRAY);

            txtTarif.setTextColor(Color.RED);
            txtTarif.setPaintFlags(
                    txtTarif.getPaintFlags() | Paint.STRIKE_THRU_TEXT_FLAG
            );

        } else {

            convertView.setBackgroundColor(Color.WHITE);

            txtTarif.setTextColor(Color.BLACK);
            txtTarif.setPaintFlags(
                    txtTarif.getPaintFlags() & (~Paint.STRIKE_THRU_TEXT_FLAG)
            );
        }

        return convertView;
    }
}
