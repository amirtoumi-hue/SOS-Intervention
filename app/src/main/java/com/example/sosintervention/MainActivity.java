
package com.example.sosintervention;

import android.content.Intent;
import android.os.Bundle;
import android.widget.CheckBox;
import android.widget.ListView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    private ArrayList<Expert> listeExperts;
    private ArrayList<Expert> expertsAffiches;
    private ExpertAdapter adapter;

    private CheckBox checkDisponibles;
    private ListView listViewExperts;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        checkDisponibles = findViewById(R.id.checkDisponibles);
        listViewExperts = findViewById(R.id.listViewExperts);

        // 1. Création de la liste des experts
        listeExperts = new ArrayList<>();
        expertsAffiches = new ArrayList<>();

        // 2. Ajout de 12 experts
        listeExperts.add(new Expert("Ahmed Ben Ali", "Plombier", 45,
                "20100101", "ahmed@example.com", 36.8065, 10.1815,
                true, android.R.drawable.ic_menu_manage));

        listeExperts.add(new Expert("Sami Trabelsi", "Electricien", 60,
                "20100202", "sami@example.com", 36.8000, 10.1800,
                false, android.R.drawable.ic_menu_manage));

        listeExperts.add(new Expert("Mohamed Gharbi", "Climatiseur", 55,
                "20100303", "mohamed@example.com", 36.8100, 10.1900,
                true, android.R.drawable.ic_menu_manage));

        listeExperts.add(new Expert("Karim Mansouri", "Menuisier", 40,
                "20100404", "karim@example.com", 36.8200, 10.2000,
                false, android.R.drawable.ic_menu_manage));

        listeExperts.add(new Expert("Yassine Jaziri", "Peintre", 35,
                "20100505", "yassine@example.com", 36.8300, 10.2100,
                true, android.R.drawable.ic_menu_manage));

        listeExperts.add(new Expert("Nader Saidi", "Mecanicien", 70,
                "20100606", "nader@example.com", 36.8400, 10.2200,
                false, android.R.drawable.ic_menu_manage));

        listeExperts.add(new Expert("Walid Kefi", "Serrurier", 50,
                "20100707", "walid@example.com", 36.8500, 10.2300,
                true, android.R.drawable.ic_menu_manage));

        listeExperts.add(new Expert("Hatem Ben Salah", "Peintre", 65,
                "20100808", "hatem@example.com", 36.8600, 10.2400,
                false, android.R.drawable.ic_menu_manage));

        listeExperts.add(new Expert("Amine Ayari", "Electricien", 48,
                "20100909", "amine@example.com", 36.8700, 10.2500,
                true, android.R.drawable.ic_menu_manage));

        listeExperts.add(new Expert("Fares Bouazizi", "Plombier", 75,
                "20101010", "fares@example.com", 36.8800, 10.2600,
                true, android.R.drawable.ic_menu_manage));

        listeExperts.add(new Expert("Oussama Nouri", "Mecanicien", 42,
                "20101111", "oussama@example.com", 36.8900, 10.2700,
                false, android.R.drawable.ic_menu_manage));

        listeExperts.add(new Expert("Bilel Hamdi", "Climatiseur", 58,
                "20101212", "bilel@example.com", 36.9000, 10.2800,
                true, android.R.drawable.ic_menu_manage));

        // 3. Affichage initial
        expertsAffiches.addAll(listeExperts);

        adapter = new ExpertAdapter(this, expertsAffiches);
        listViewExperts.setAdapter(adapter);

        // 4. Filtrage des experts disponibles
        checkDisponibles.setOnCheckedChangeListener((buttonView, isChecked) -> {

            expertsAffiches.clear();

            for (Expert expert : listeExperts) {
                if (!isChecked || expert.isEstDisponible()) {
                    expertsAffiches.add(expert);
                }
            }

            adapter.notifyDataSetChanged();
        });

        // 5. Ouverture de la page détail
        listViewExperts.setOnItemClickListener((parent, view, position, id) -> {

            Expert expert = expertsAffiches.get(position);

            Intent intent = new Intent(MainActivity.this, DetailActivity.class);

            intent.putExtra("TA_NOM", expert.getNom());
            intent.putExtra("TA_SPECIALITE", expert.getSpecialite());
            intent.putExtra("TA_TARIF", expert.getTarifHoraire());
            intent.putExtra("TA_TELEPHONE", expert.getTelephone());
            intent.putExtra("TA_EMAIL", expert.getEmail());
            intent.putExtra("TA_LATITUDE", expert.getLatitude());
            intent.putExtra("TA_LONGITUDE", expert.getLongitude());
            intent.putExtra("TA_DISPONIBLE", expert.isEstDisponible());
            intent.putExtra("TA_POSITION", position + 1);
            intent.putExtra("TA_TOTAL", listeExperts.size());

            startActivity(intent);
        });
    }
}
