package com.example.sosintervention;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Paint;
import android.view.*;
import android.widget.*;
import java.text.DecimalFormat;
import java.util.ArrayList;

public class ExpertAdapter extends ArrayAdapter<Expert> {

    public ExpertAdapter(Context context, ArrayList<Expert> experts) {
        super(context, 0, experts);
    }

    @Override
    public View getView(int position, View v, ViewGroup parent) {
        if (v == null) {
            v = LayoutInflater.from(getContext()).inflate(R.layout.item_expert, parent, false);
        }
        Expert e = getItem(position);

        ImageView icone = v.findViewById(R.id.imgIcone);
        TextView nom = v.findViewById(R.id.txtNom);
        TextView spec = v.findViewById(R.id.txtSpecialite);
        TextView tarif = v.findViewById(R.id.txtTarif);
        View dispo = v.findViewById(R.id.viewDispo);

        icone.setImageResource(e.iconeResId);
        nom.setText(e.nom);
        spec.setText(e.specialite);
        tarif.setText(new DecimalFormat("0.##").format(e.tarifHoraire) + " DT/h");
        dispo.getBackground().mutate().setTint(e.estDisponible ? Color.GREEN : Color.RED);

        if (!e.estDisponible && e.tarifHoraire > 50) {
            v.setBackgroundColor(Color.LTGRAY);
            tarif.setTextColor(Color.RED);
            tarif.setPaintFlags(tarif.getPaintFlags() | Paint.STRIKE_THRU_TEXT_FLAG);
        } else {
            v.setBackgroundColor(Color.TRANSPARENT);
            tarif.setTextColor(spec.getTextColors());
            tarif.setPaintFlags(tarif.getPaintFlags() & ~Paint.STRIKE_THRU_TEXT_FLAG);
        }
        return v;
    }
}
