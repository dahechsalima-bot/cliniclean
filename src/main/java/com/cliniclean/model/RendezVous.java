package com.cliniclean.model;

import java.time.LocalDateTime;

public class RendezVous {
    private int id;
    private Patient patient;
    private Medecin medecin;
    private LocalDateTime dateHeure;
    private StatutEnum statut;

    public RendezVous(int id, Patient patient, Medecin medecin, LocalDateTime dateHeure, StatutEnum statut) {
        this.id = id;
        this.patient = patient;
        this.medecin = medecin;
        this.dateHeure = dateHeure;
        this.statut = statut;
    }

    // Getters et Setters
    public int getId() { return id; }
    public Patient getPatient() { return patient; }
    public Medecin getMedecin() { return medecin; }
    public LocalDateTime getDateHeure() { return dateHeure; }
    public StatutEnum getStatut() { return statut; }
    public void setStatut(StatutEnum statut) { this.statut = statut; }
}