package com.example.sosintervention;
import java.util.ArrayList;

public class Expert {
    String nom, specialite, telephone, email;
    double tarifHoraire, latitude, longitude;
    boolean estDisponible;
    int iconeResId;

    public Expert(String nom, String specialite, double tarifHoraire, String telephone,
                  String email, double latitude, double longitude,
                  boolean estDisponible, int iconeResId) {
        this.nom = nom;
        this.specialite = specialite;
        this.tarifHoraire = tarifHoraire;
        this.telephone = telephone;
        this.email = email;
        this.latitude = latitude;
        this.longitude = longitude;
        this.estDisponible = estDisponible;
        this.iconeResId = iconeResId;
    }

    public static ArrayList<Expert> charger() {
        ArrayList<Expert> l = new ArrayList<>();
        ajouter(l, "Ali Ben Salah", "Plombier", 40, true, R.drawable.ic_plombier);
        ajouter(l, "Sami Trabelsi", "Serrurier", 60, false, R.drawable.ic_serrurier);
        ajouter(l, "Mouna Gharbi", "Machine à café", 35, true, R.drawable.ic_cafe);
        ajouter(l, "Karim Jaziri", "Télécom", 55, true, R.drawable.ic_telecom);
        ajouter(l, "Hatem Mejri", "Électricien", 45, false, R.drawable.ic_electricien);
        ajouter(l, "Rim Chaabane", "Plombier", 70, false, R.drawable.ic_plombier);
        ajouter(l, "Walid Hamdi", "Serrurier", 50, true, R.drawable.ic_serrurier);
        ajouter(l, "Nadia Ferchichi", "Télécom", 30, false, R.drawable.ic_telecom);
        ajouter(l, "Anis Bouazizi", "Électricien", 65, true, R.drawable.ic_electricien);
        ajouter(l, "Salma Dridi", "Machine à café", 55, false, R.drawable.ic_cafe);
        ajouter(l, "Fares Ayari", "Plombier", 38, true, R.drawable.ic_plombier);
        ajouter(l, "Ines Khelifi", "Électricien", 50, false, R.drawable.ic_electricien);
        return l;
    }

    private static void ajouter(ArrayList<Expert> l, String nom, String spec,
                                double tarif, boolean dispo, int icone) {
        int i = l.size();
        l.add(new Expert(nom, spec, tarif, "+216200000" + (10 + i),
                "expert" + (i + 1) + "@example.com",
                36.80 + i * 0.005, 10.18 + i * 0.005, dispo, icone));
    }
}
