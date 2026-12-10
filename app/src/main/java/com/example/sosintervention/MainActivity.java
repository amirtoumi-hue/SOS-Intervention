
package com.example.sosintervention;

import android.content.Intent;
import android.os.Bundle;
import android.widget.CheckBox;
import android.widget.ListView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    private ArrayList<Expert> experts;
    private ExpertAdapter adapter;
    private CheckBox checkAvailable;
    private ListView listViewExperts;

    // 1. Initialisation de l'application
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        checkAvailable = findViewById(R.id.checkAvailable);
        listViewExperts = findViewById(R.id.listViewExperts);

        // 2. Chargement des experts
        chargerExperts();

        // 3. Creation de l'adapter
        adapter = new ExpertAdapter(this, experts);
        listViewExperts.setAdapter(adapter);

        // 4. Filtrage dynamique
        checkAvailable.setOnCheckedChangeListener((buttonView, isChecked) -> {
            adapter.filtrer(isChecked);
        });

        // 5. Navigation vers DetailActivity
        listViewExperts.setOnItemClickListener((parent, view, position, id) -> {

            Expert expert = adapter.getItem(position);

            Intent intent = new Intent(MainActivity.this, DetailActivity.class);

            intent.putExtra("TA_EXPERT_NOM", expert.getNom());
            intent.putExtra("TA_EXPERT_SPECIALITE", expert.getSpecialite());
            intent.putExtra("TA_EXPERT_TARIF", expert.getTarifHoraire());
            intent.putExtra("TA_EXPERT_TELEPHONE", expert.getTelephone());
            intent.putExtra("TA_EXPERT_EMAIL", expert.getEmail());
            intent.putExtra("TA_EXPERT_LATITUDE", expert.getLatitude());
            intent.putExtra("TA_EXPERT_LONGITUDE", expert.getLongitude());
            intent.putExtra("TA_EXPERT_DISPONIBLE", expert.isEstDisponible());
            intent.putExtra("TA_EXPERT_ICONE", expert.getIconeResId());
            intent.putExtra("TA_EXPERT_POSITION", position);
            intent.putExtra("TA_EXPERT_TOTAL", adapter.getCount());

            startActivity(intent);
        });
    }

    // 6. Chargement des 12 experts
    private void chargerExperts() {

        experts = new ArrayList<>();

        experts.add(new Expert(
                "Ahmed Ben Ali", "Plombier",
                35, "22111222", "ahmed@gmail.com",
                36.8065, 10.1815, true,
                android.R.drawable.ic_menu_manage
        ));

        experts.add(new Expert(
                "Mohamed Trabelsi", "Serrurier",
                45, "22111223", "mohamed@gmail.com",
                36.8000, 10.1800, true,
                android.R.drawable.ic_menu_edit
        ));

        experts.add(new Expert(
                "Sami Ben Salem", "Electricien",
                60, "22111224", "sami@gmail.com",
                36.8100, 10.1900, false,
                android.R.drawable.ic_menu_preferences
        ));

        experts.add(new Expert(
                "Karim Mansouri", "Reparateur Telecom",
                50, "22111225", "karim@gmail.com",
                36.8200, 10.1700, true,
                android.R.drawable.ic_menu_call
        ));

        experts.add(new Expert(
                "Ali Gharbi", "Reparateur machine a cafe",
                75, "22111226", "ali@gmail.com",
                36.8300, 10.1600, false,
                android.R.drawable.ic_menu_view
        ));

        experts.add(new Expert(
                "Hatem Jaziri", "Climatisation",
                55, "22111227", "hatem@gmail.com",
                36.7900, 10.2000, true,
                android.R.drawable.ic_menu_compass
        ));

        experts.add(new Expert(
                "Walid Saidi", "Menuisier",
                40, "22111228", "walid@gmail.com",
                36.7800, 10.1900, true,
                android.R.drawable.ic_menu_manage
        ));

        experts.add(new Expert(
                "Nader Kefi", "Peintre",
                65, "22111229", "nader@gmail.com",
                36.7700, 10.1800, false,
                android.R.drawable.ic_menu_edit
        ));

        experts.add(new Expert(
                "Yassine Ayari", "Reparateur television",
                48, "22111230", "yassine@gmail.com",
                36.8150, 10.1850, true,
                android.R.drawable.ic_menu_info_details
        ));

        experts.add(new Expert(
                "Fares Chaabane", "Expert informatique",
                80, "22111231", "fares@gmail.com",
                36.8250, 10.1950, false,
                android.R.drawable.ic_menu_search
        ));

        experts.add(new Expert(
                "Oussama Khalfallah", "Reparateur electromenager",
                45, "22111232", "oussama@gmail.com",
                36.8050, 10.1750, true,
                android.R.drawable.ic_menu_help
        ));

        experts.add(new Expert(
                "Bilel Haddad", "Technicien gaz",
                55, "22111233", "bilel@gmail.com",
                36.7950, 10.1650, false,
                android.R.drawable.ic_menu_directions
        ));
    }
}
