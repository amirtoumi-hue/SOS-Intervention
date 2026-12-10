
package com.example.sosintervention;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Paint;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import java.util.List;

public class ExpertAdapter extends ArrayAdapter<Expert> {

    public ExpertAdapter(Context context, List<Expert> experts) {
        super(context, 0, experts);
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {

        View view = convertView;

        if (view == null) {
            view = LayoutInflater.from(getContext())
                    .inflate(R.layout.item_expert, parent, false);
        }

        Expert expert = getItem(position);

        if (expert == null) {
            return view;
        }

        LinearLayout row = view.findViewById(R.id.rowExpert);
        ImageView image = view.findViewById(R.id.imageSpecialite);
        TextView nom = view.findViewById(R.id.textNom);
        TextView specialite = view.findViewById(R.id.textSpecialite);
        TextView tarif = view.findViewById(R.id.textTarif);
        TextView disponibilite = view.findViewById(R.id.textDisponibilite);

        nom.setText(expert.getNom());
        specialite.setText(expert.getSpecialite());
        tarif.setText(expert.getTarifHoraire() + " DT/h");

        image.setImageResource(expert.getIconeResId());

        if (expert.isEstDisponible()) {
            disponibilite.setText("Disponible");
            disponibilite.setTextColor(Color.rgb(46, 125, 50));
        } else {
            disponibilite.setText("Non disponible");
            disponibilite.setTextColor(Color.RED);
        }

        // 1. Réinitialisation du style
        row.setBackgroundColor(Color.WHITE);
        tarif.setTextColor(Color.rgb(21, 101, 192));
        tarif.setPaintFlags(
                tarif.getPaintFlags() & (~Paint.STRIKE_THRU_TEXT_FLAG)
        );

        // 2. Expert indisponible avec tarif supérieur à 50 DT
        if (!expert.isEstDisponible()
                && expert.getTarifHoraire() > 50) {

            row.setBackgroundColor(Color.LTGRAY);
            tarif.setTextColor(Color.RED);
            tarif.setPaintFlags(
                    tarif.getPaintFlags() | Paint.STRIKE_THRU_TEXT_FLAG
            );
        }

        return view;
    }
}
