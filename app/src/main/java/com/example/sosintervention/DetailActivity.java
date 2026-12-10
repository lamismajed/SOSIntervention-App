package com.example.sosintervention;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class DetailActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);

        Intent i = getIntent();
        String nom = i.getStringExtra("LM_EXPERT_NOM");
        String spec = i.getStringExtra("LM_EXPERT_SPECIALITE");
        String tel = i.getStringExtra("LM_EXPERT_TELEPHONE");
        String email = i.getStringExtra("LM_EXPERT_EMAIL");
        double lat = i.getDoubleExtra("LM_EXPERT_LATITUDE", 0);
        double lon = i.getDoubleExtra("LM_EXPERT_LONGITUDE", 0);

        ImageView img = findViewById(R.id.imgDetail);
        img.setImageResource(i.getIntExtra("LM_EXPERT_ICONE", 0));

        TextView infos = findViewById(R.id.txtInfos);
        infos.setText("Intervenant n°" + (i.getIntExtra("LM_EXPERT_POSITION", 0) + 1)
                + " sur " + i.getIntExtra("LM_EXPERT_TOTAL", 0)
                + "\n\nNom : " + nom
                + "\nSpécialité : " + spec
                + "\nTarif : " + i.getDoubleExtra("LM_EXPERT_TARIF", 0) + " DT/h"
                + "\nTéléphone : " + tel
                + "\nEmail : " + email
                + "\nPosition GPS : " + lat + ", " + lon
                + "\nDisponible : " + (i.getBooleanExtra("LM_EXPERT_DISPO", false) ? "Oui" : "Non"));

        findViewById(R.id.btnAppeler).setOnClickListener(v ->
                lancer(new Intent(Intent.ACTION_DIAL, Uri.parse("tel:" + tel))));

        findViewById(R.id.btnLocaliser).setOnClickListener(v ->
                lancer(new Intent(Intent.ACTION_VIEW,
                        Uri.parse("geo:" + lat + "," + lon + "?q=" + lat + "," + lon))));

        findViewById(R.id.btnDevis).setOnClickListener(v -> {
            Intent mail = new Intent(Intent.ACTION_SENDTO, Uri.parse("mailto:" + email));
            mail.putExtra(Intent.EXTRA_EMAIL, new String[]{email});
            mail.putExtra(Intent.EXTRA_SUBJECT, "Demande de devis - " + spec);
            mail.putExtra(Intent.EXTRA_TEXT, "Bonjour " + nom
                    + ",\n\nJe souhaite un devis pour une intervention (" + spec + ")."
                    + "\n\nCordialement,\nLamis Majed");
            lancer(mail);
        });
    }

    private void lancer(Intent intent) {
        if (intent.resolveActivity(getPackageManager()) != null) {
            startActivity(intent);
        } else {
            Toast.makeText(this, "Aucune application disponible pour cette action",
                    Toast.LENGTH_LONG).show();
        }
    }
}