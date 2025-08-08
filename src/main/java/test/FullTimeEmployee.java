package test;

import java.time.LocalDate;

public class FullTimeEmployee extends Employee{
    private double salaireMensuel;

    public FullTimeEmployee(String id, String nom, String prenom, LocalDate dateNaissance, double salaireMensuel) {
        super(id, nom, prenom, dateNaissance);
        this.salaireMensuel = salaireMensuel;
    }

    public double getSalaireMensuel() {
        return salaireMensuel;
    }

    @Override
    public double calculerSalaire() {
        return salaireMensuel;
    }
}
