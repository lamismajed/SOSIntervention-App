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