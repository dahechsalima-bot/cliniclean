package com.cliniclean.model;

public class DossierMedical {
    private int id;
    private Patient patient;
    private String antecedents;

    public DossierMedical(int id, Patient patient, String antecedents) {
        this.id = id;
        this.patient = patient;
        this.antecedents = antecedents;
    }

    public int getId() { return id; }
    public Patient getPatient() { return patient; }
    public String getAntecedents() { return antecedents; }
}