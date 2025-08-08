package test;

import java.time.LocalDate;

public class PartTimeEmployee extends Employee {
    private double tauxHoraire;
    private int heuresTravailles;

    public PartTimeEmployee(String id, String nom, String prenom, LocalDate dateNaissance, double tauxHoraire) {
        super(id, nom, prenom, dateNaissance);
        this.tauxHoraire = tauxHoraire;
        this.heuresTravailles = 0;
    }

    public double getTauxHoraire() {
        return tauxHoraire;
    }

    public int getHeuresTravailles() {
        return heuresTravailles;
    }

    @Override
    public double calculerSalaire() {
        return heuresTravailles * tauxHoraire;
    }
}
