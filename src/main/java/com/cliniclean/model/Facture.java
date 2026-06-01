package com.cliniclean.model;

public class Facture {
    private int id;
    private RendezVous rendezVous;
    private double montant;
    private boolean estPayee;

    // Le constructeur
    public Facture(int id, RendezVous rendezVous, double montant) {
        this.id = id;
        this.rendezVous = rendezVous;
        this.montant = montant;
        this.estPayee = false; // Par défaut, une nouvelle facture n'est pas payée
    }

    // Méthode pour encaisser le paiement
    public void encaisser() {
        this.estPayee = true;
    }

    // Affichage propre de la facture
    public void imprimer() {
        System.out.println("🧾 FACTURE n°" + id);
        System.out.println("   Patient   : " + rendezVous.getPatient().getNom());
        System.out.println("   Médecin   : Dr. " + rendezVous.getMedecin().getNom());
        System.out.println("   Montant   : " + montant + " €");
        System.out.println("   Statut    : " + (estPayee ? "✅ PAYÉE" : "⏳ EN ATTENTE DE PAIEMENT"));
    }

    // Getters
    public int getId() { return id; }
    public RendezVous getRendezVous() { return rendezVous; }
    public double getMontant() { return montant; }
    public boolean isEstPayee() { return estPayee; }
}