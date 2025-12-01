package models;

public class Enseignant {

    private String cin;        // PRIMARY KEY
    private String nom;
    private String prenom;
    private String password;
    private String matiere;

    public Enseignant() {}

    public Enseignant(String cin, String nom, String prenom, String password, String matiere) {
        this.cin = cin;
        this.nom = nom;
        this.prenom = prenom;
        this.password = password;
        this.matiere = matiere;
    }

    public String getCin() {
        return cin;
    }

    public void setCin(String cin) {
        this.cin = cin;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getMatiere() {
        return matiere;
    }

    public void setMatiere(String matiere) {
        this.matiere = matiere;
    }

    @Override
    public String toString() {
        return "Enseignant{" +
                "cin='" + cin + '\'' +
                ", nom='" + nom + '\'' +
                ", prenom='" + prenom + '\'' +
                ", matiere='" + matiere + '\'' +
                '}';
    }
}
