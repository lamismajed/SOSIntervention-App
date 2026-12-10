package com.example.sosintervention;
import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class DetailActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);

        Intent i = getIntent();
        ImageView img = findViewById(R.id.imgDetail);
        img.setImageResource(i.getIntExtra("LM_EXPERT_ICONE", 0));

        TextView infos = findViewById(R.id.txtInfos);
        infos.setText("Intervenant n°" + (i.getIntExtra("LM_EXPERT_POSITION", 0) + 1)
                + " sur " + i.getIntExtra("LM_EXPERT_TOTAL", 0)
                + "\n\nNom : " + i.getStringExtra("LM_EXPERT_NOM")
                + "\nSpécialité : " + i.getStringExtra("LM_EXPERT_SPECIALITE")
                + "\nTarif : " + i.getDoubleExtra("LM_EXPERT_TARIF", 0) + " DT/h"
                + "\nTéléphone : " + i.getStringExtra("LM_EXPERT_TELEPHONE")
                + "\nEmail : " + i.getStringExtra("LM_EXPERT_EMAIL")
                + "\nPosition GPS : " + i.getDoubleExtra("LM_EXPERT_LATITUDE", 0)
                + ", " + i.getDoubleExtra("LM_EXPERT_LONGITUDE", 0)
                + "\nDisponible : " + (i.getBooleanExtra("LM_EXPERT_DISPO", false) ? "Oui" : "Non"));
    }
}