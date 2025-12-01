package models;

public class Etudiant {

    private String cin;        // PRIMARY KEY
    private String nom;
    private String prenom;
    private String password;
    private String classe;

    public Etudiant() {}

    public Etudiant(String cin, String nom, String prenom, String password, String classe) {
        this.cin = cin;
        this.nom = nom;
        this.prenom = prenom;
        this.password = password;
        this.classe = classe;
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

    public String getClasse() {
        return classe;
    }

    public void setClasse(String classe) {
        this.classe = classe;
    }

    @Override
    public String toString() {
        return "Etudiant{" +
                "cin='" + cin + '\'' +
                ", nom='" + nom + '\'' +
                ", prenom='" + prenom + '\'' +
                ", classe='" + classe + '\'' +
                '}';
    }
}
