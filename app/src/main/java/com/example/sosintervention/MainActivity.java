package com.example.sosintervention;

import android.widget.ListView;
import android.widget.CheckBox;
import java.util.ArrayList;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        ArrayList<Expert> tous = Expert.charger();
        ExpertAdapter adapter = new ExpertAdapter(this, new ArrayList<>(tous));
        ListView liste = findViewById(R.id.listExperts);
        liste.setAdapter(adapter);
        liste.setOnItemClickListener((parent, view, position, id) -> {
            Expert e = adapter.getItem(position);
            android.content.Intent i = new android.content.Intent(this, DetailActivity.class);
            i.putExtra("LM_EXPERT_NOM", e.nom);
            i.putExtra("LM_EXPERT_SPECIALITE", e.specialite);
            i.putExtra("LM_EXPERT_TARIF", e.tarifHoraire);
            i.putExtra("LM_EXPERT_TELEPHONE", e.telephone);
            i.putExtra("LM_EXPERT_EMAIL", e.email);
            i.putExtra("LM_EXPERT_LATITUDE", e.latitude);
            i.putExtra("LM_EXPERT_LONGITUDE", e.longitude);
            i.putExtra("LM_EXPERT_DISPO", e.estDisponible);
            i.putExtra("LM_EXPERT_ICONE", e.iconeResId);
            i.putExtra("LM_EXPERT_POSITION", position);
            i.putExtra("LM_EXPERT_TOTAL", adapter.getCount());
            startActivity(i);
        });
        CheckBox chk = findViewById(R.id.chkDispo);
        chk.setOnCheckedChangeListener((bouton, coche) -> {
            adapter.clear();
            for (Expert e : tous) {
                if (!coche || e.estDisponible) adapter.add(e);
            }
            adapter.notifyDataSetChanged();
        });
    }
}