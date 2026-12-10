
package com.example.sosintervention;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class DetailActivity extends AppCompatActivity {

    private String telephone;
    private String email;
    private double latitude;
    private double longitude;
    private String nom;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);

        // 1. Récupération des données
        Intent intent = getIntent();

        nom = intent.getStringExtra("TA_NOM");
        String specialite = intent.getStringExtra("TA_SPECIALITE");
        double tarif = intent.getDoubleExtra("TA_TARIF", 0);
        telephone = intent.getStringExtra("TA_TELEPHONE");
        email = intent.getStringExtra("TA_EMAIL");
        latitude = intent.getDoubleExtra("TA_LATITUDE", 0);
        longitude = intent.getDoubleExtra("TA_LONGITUDE", 0);
        boolean disponible = intent.getBooleanExtra("TA_DISPONIBLE", false);
        int position = intent.getIntExtra("TA_POSITION", 1);
        int total = intent.getIntExtra("TA_TOTAL", 12);

        // 2. Affichage des informations
        TextView detailNom = findViewById(R.id.detailNom);
        TextView detailSpecialite = findViewById(R.id.detailSpecialite);
        TextView detailTarif = findViewById(R.id.detailTarif);
        TextView detailTelephone = findViewById(R.id.detailTelephone);
        TextView detailEmail = findViewById(R.id.detailEmail);
        TextView detailDisponibilite = findViewById(R.id.detailDisponibilite);
        TextView detailPosition = findViewById(R.id.detailPosition);

        detailNom.setText("Nom : " + nom);
        detailSpecialite.setText("Spécialité : " + specialite);
        detailTarif.setText("Tarif : " + tarif + " DT/h");
        detailTelephone.setText("Téléphone : " + telephone);
        detailEmail.setText("Email : " + email);

        if (disponible) {
            detailDisponibilite.setText("Disponible");
            detailDisponibilite.setTextColor(0xFF2E7D32);
        } else {
            detailDisponibilite.setText("Non disponible");
            detailDisponibilite.setTextColor(0xFFFF0000);
        }

        detailPosition.setText(
                "Intervenant n°" + position + " sur " + total
        );

        // 3. Bouton Appeler
        Button btnAppeler = findViewById(R.id.btnAppeler);

        btnAppeler.setOnClickListener(v -> {
            Intent appelIntent = new Intent(
                    Intent.ACTION_DIAL,
                    Uri.parse("tel:" + telephone)
            );

            if (appelIntent.resolveActivity(getPackageManager()) != null) {
                startActivity(appelIntent);
            } else {
                Toast.makeText(this,
                        "Aucune application d'appel disponible",
                        Toast.LENGTH_SHORT).show();
            }
        });

        // 4. Bouton Localiser
        Button btnLocaliser = findViewById(R.id.btnLocaliser);

        btnLocaliser.setOnClickListener(v -> {
            Uri locationUri = Uri.parse(
                    "geo:" + latitude + "," + longitude
            );

            Intent mapIntent = new Intent(
                    Intent.ACTION_VIEW,
                    locationUri
            );

            if (mapIntent.resolveActivity(getPackageManager()) != null) {
                startActivity(mapIntent);
            } else {
                Toast.makeText(this,
                        "Aucune application de carte disponible",
                        Toast.LENGTH_SHORT).show();
            }
        });

        // 5. Bouton Demander un devis
        Button btnDevis = findViewById(R.id.btnDevis);

        btnDevis.setOnClickListener(v -> {
            Intent emailIntent = new Intent(
                    Intent.ACTION_SENDTO,
                    Uri.parse("mailto:" + email)
            );

            emailIntent.putExtra(
                    Intent.EXTRA_SUBJECT,
                    "Demande de devis - SOS Intervention"
            );

            emailIntent.putExtra(
                    Intent.EXTRA_TEXT,
                    "Bonjour " + nom
                            + ",\nJe souhaite demander un devis pour votre service.\n\n"
                            + "Cordialement,\nToumi Amir"
            );

            if (emailIntent.resolveActivity(getPackageManager()) != null) {
                startActivity(emailIntent);
            } else {
                Toast.makeText(this,
                        "Aucune application email disponible",
                        Toast.LENGTH_SHORT).show();
            }
        });
    }
}
