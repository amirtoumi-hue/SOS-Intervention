
package com.example.sosintervention;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class DetailActivity extends AppCompatActivity {

    private String nom, specialite, telephone, email;
    private double tarif, latitude, longitude;
    private boolean disponible;
    private int icone, position, total;
    //aaaaaaaaaaaaaa

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);

        Intent intent = getIntent();

        nom = intent.getStringExtra("TA_EXPERT_NOM");
        specialite = intent.getStringExtra("TA_EXPERT_SPECIALITE");
        tarif = intent.getDoubleExtra("TA_EXPERT_TARIF", 0);
        telephone = intent.getStringExtra("TA_EXPERT_TELEPHONE");
        email = intent.getStringExtra("TA_EXPERT_EMAIL");
        latitude = intent.getDoubleExtra("TA_EXPERT_LATITUDE", 0);
        longitude = intent.getDoubleExtra("TA_EXPERT_LONGITUDE", 0);
        disponible = intent.getBooleanExtra("TA_EXPERT_DISPONIBLE", false);
        icone = intent.getIntExtra("TA_EXPERT_ICONE", 0);
        position = intent.getIntExtra("TA_EXPERT_POSITION", 0);
        total = intent.getIntExtra("TA_EXPERT_TOTAL", 0);

        ImageView detailIcone = findViewById(R.id.detailIcone);
        TextView detailNom = findViewById(R.id.detailNom);
        TextView detailSpecialite = findViewById(R.id.detailSpecialite);
        TextView detailTarif = findViewById(R.id.detailTarif);
        TextView detailTelephone = findViewById(R.id.detailTelephone);
        TextView detailEmail = findViewById(R.id.detailEmail);
        TextView detailDisponibilite = findViewById(R.id.detailDisponibilite);
        TextView detailPosition = findViewById(R.id.detailPosition);

        Button btnAppeler = findViewById(R.id.btnAppeler);
        Button btnLocaliser = findViewById(R.id.btnLocaliser);
        Button btnDevis = findViewById(R.id.btnDevis);

        detailIcone.setImageResource(icone);
        detailNom.setText(nom);
        detailSpecialite.setText(specialite);
        detailTarif.setText(tarif + " DT/h");
        detailTelephone.setText("Téléphone : " + telephone);
        detailEmail.setText("Email : " + email);

        detailDisponibilite.setText(
                disponible ? "Disponible" : "Indisponible"
        );

        detailPosition.setText(
                "Intervenant n°" + (position + 1) + " sur " + total
        );


        btnAppeler.setOnClickListener(v -> {
            Intent appelIntent = new Intent(
                    Intent.ACTION_DIAL,
                    Uri.parse("tel:" + telephone)
            );

            if (appelIntent.resolveActivity(getPackageManager()) != null) {
                startActivity(appelIntent);
            } else {
                Toast.makeText(this, "Application téléphone indisponible",
                        Toast.LENGTH_SHORT).show();
            }
        });


        btnLocaliser.setOnClickListener(v -> {
            Uri location = Uri.parse("geo:" + latitude + "," + longitude);
            Intent mapIntent = new Intent(Intent.ACTION_VIEW, location);

            if (mapIntent.resolveActivity(getPackageManager()) != null) {
                startActivity(mapIntent);
            } else {
                Toast.makeText(this, "Application Maps indisponible",
                        Toast.LENGTH_SHORT).show();
            }
        });


        btnDevis.setOnClickListener(v -> {
            String objet = "Demande de devis - SOS Intervention";

            String corps = "Bonjour " + nom + ",\n\n"
                    + "Je souhaite demander un devis pour : " + specialite
                    + ".\n\nMerci.\n\nCordialement,\nToumi Amir";

            Intent emailIntent = new Intent(
                    Intent.ACTION_SENDTO,
                    Uri.fromParts("mailto", email, null)
            );

            emailIntent.putExtra(Intent.EXTRA_SUBJECT, objet);
            emailIntent.putExtra(Intent.EXTRA_TEXT, corps);

            if (emailIntent.resolveActivity(getPackageManager()) != null) {
                startActivity(emailIntent);
            } else {
                Toast.makeText(this, "Application email indisponible",
                        Toast.LENGTH_SHORT).show();
            }
        });
    }
}
