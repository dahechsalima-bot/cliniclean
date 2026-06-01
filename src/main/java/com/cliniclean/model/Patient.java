package com.cliniclean.model;

import java.time.LocalDate;

public class Patient {
    private int id;
    private String secu;
    private String nom;
    private String prenom;
    private char genre;
    private String email;
    private LocalDate dateNaissance;

    // Constructeur complet
    public Patient(int id, String secu, String nom, String prenom, char genre, String email, LocalDate dateNaissance) {
        this.id = id;
        this.secu = secu;
        this.nom = nom;
        this.prenom = prenom;
        this.genre = genre;
        this.email = email;
        this.dateNaissance = dateNaissance;
    }

    // Getters et Setters
    public int getId() { return id; }
    public String getSecu() { return secu; }
    public String getNom() { return nom; }
    public String getPrenom() { return prenom; }
    public char getGenre() { return genre; }
    public String getEmail() { return email; }
    public LocalDate getDateNaissance() { return dateNaissance; }
}