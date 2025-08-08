package test;

import java.time.LocalDate;

/**
 * IMPORTANT :
 * une classe abstraite est comme une classe normale, à quelques differences près :
 * 1. Une classe abstraite peut contenir des méthodes abstraites et des méthodes non-abstraites
 * 2. Une classe abstraite ne PEUT PAS être instancié (pas de "new")
 * 3. Une classe abstraite a pour vocation d'être héritée par des classes filles.
 */
public abstract class Employee {
    private String id;
    private String nom;
    private String prenom;
    private LocalDate dateNaissance;

    public Employee(String id, String nom, String prenom, LocalDate dateNaissance) {
        this.id = id;
        this.nom = nom;
        this.prenom = prenom;
        this.dateNaissance = dateNaissance;
    }

    public Employee(String id, String nom, String prenom) {
        this.id = id;
        this.nom = nom;
        this.prenom = prenom;
    }

    public String getId() {
        return id;
    }

    public String getNom() {
        return nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public LocalDate getDateNaissance() {
        return dateNaissance;
    }

    public abstract double calculerSalaire();


}
