package com.cliniclean.engine;

import com.cliniclean.model.StatutEnum;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.Period;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class DataCleaner {

    private static final Map<String, String> dictionnaireVilles = new HashMap<>();
    static {
        dictionnaireVilles.put("75000", "Paris");
        dictionnaireVilles.put("31000", "Toulouse");
        dictionnaireVilles.put("13000", "Marseille");
    }

    public static String extraireChiffresSecu(String raw) {
        if (raw == null) return "";
        return raw.replaceAll("[^0-9]", "");
    }

    public static boolean validerLongueurSecu(String secu) {
        return secu != null && secu.length() == 15;
    }

    public static boolean validerEmail(String email) {
        if (email == null) return false;
        String emailRegex = "^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,6}$";
        return email.matches(emailRegex);
    }

    public static String nettoyerEspaces(String raw) {
        if (raw == null) return "";
        return raw.trim().replaceAll("\\s+", " ");
    }

    public static String formatNom(String nom) {
        if (nom == null) return "";
        return nom.trim().toUpperCase();
    }

    public static String formatPrenom(String prenom) {
        if (prenom == null || prenom.trim().isEmpty()) return "";
        String p = prenom.trim().toLowerCase();
        return p.substring(0, 1).toUpperCase() + p.substring(1);
    }

    public static double corrigerTemperature(double temp) {
        if (temp > 45.0) {
            return temp / 10.0;
        }
        return temp;
    }

    public static boolean estIncoherenceGynEco(char genre, String specialite) {
        return (genre == 'M' || genre == 'H') && "Gynecologie".equalsIgnoreCase(specialite);
    }

    public static boolean estDateDansLeFutur(LocalDate date) {
        if (date == null) return false;
        return date.isAfter(LocalDate.now());
    }

    public static String corrigerVilleParCodePostal(String cp, String villeActuelle) {
        if (dictionnaireVilles.containsKey(cp)) {
            return dictionnaireVilles.get(cp);
        }
        return villeActuelle;
    }

    public static LocalDate parseDateFlexible(String rawDate) {
        if (rawDate == null || rawDate.trim().isEmpty()) return null;
        String clean = rawDate.trim();
        String[] patterns = {"dd/MM/yyyy", "yyyy-MM-dd", "dd-MM-yy"};
        
        for (String pattern : patterns) {
            try {
                return LocalDate.parse(clean, DateTimeFormatter.ofPattern(pattern));
            } catch (Exception ignored) {}
        }
        return null;
    }

    public static double corrigerMontantNegatif(double montant) {
        return Math.abs(montant);
    }

    public static String gererValeurManquante(String champ, String valeurParDefaut) {
        return Optional.ofNullable(champ)
                .map(String::trim)
                .filter(s -> !s.isEmpty() && !s.equalsIgnoreCase("NULL") && !s.equalsIgnoreCase("N/A"))
                .orElse(valeurParDefaut);
    }

    public static String padCodePostal(String cp) {
        if (cp == null) return "00000";
        String clean = cp.replaceAll("[^0-9]", "");
        try {
            int num = Integer.parseInt(clean);
            return String.format("%05d", num);
        } catch (NumberFormatException e) {
            return "00000";
        }
    }

    public static char standardiserGenre(String rawGenre) {
        if (rawGenre == null) return 'I';
        switch (rawGenre.trim().toLowerCase()) {
            case "homme":
            case "h":
            case "m":
            case "man":
                return 'M';
            case "femme":
            case "f":
            case "woman":
                return 'F';
            default:
                return 'I';
        }
    }

    public static String reparerEncoding(String raw) {
        if (raw == null) return "";
        return raw.replace("Ã©", "é").replace("Ã", "à");
    }

    public static StatutEnum parseStatut(String rawStatut) {
        try {
            return StatutEnum.valueOf(rawStatut.trim().toUpperCase());
        } catch (Exception e) {
            return null;
        }
    }

    public static boolean estMineurSansTuteur(LocalDate dateNaissance, boolean aUnTuteur) {
        if (dateNaissance == null) return false;
        int age = Period.between(dateNaissance, LocalDate.now()).getYears();
        return age < 18 && !aUnTuteur;
    }

    public static double verifierCoherenceFactureStatut(StatutEnum statutRDV, double montantFacture) {
        if (statutRDV == StatutEnum.ANNULE && montantFacture > 0) {
            return 0.0;
        }
        return montantFacture;
    }

    // Règle 16 : Heure de début de rendez-vous manquante (Complétion automatique)
    public static java.time.LocalTime gererHeureManquante(java.time.LocalTime heureSaisie) {
        if (heureSaisie == null) {
            return java.time.LocalTime.of(8, 0); // Par défaut 08:00 du matin si absent
        }
        return heureSaisie;
    }
}