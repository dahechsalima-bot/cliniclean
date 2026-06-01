package com.cliniclean.model;

public class Medecin {
    private int id;
    private String nom;
    private String specialite;

    public Medecin(int id, String nom, String specialite) {
        this.id = id;
        this.nom = nom;
        this.specialite = specialite;
    }

    // Getters
    public int getId() { return id; }
    public String getNom() { return nom; }
    public String getSpecialite() { return specialite; }
}