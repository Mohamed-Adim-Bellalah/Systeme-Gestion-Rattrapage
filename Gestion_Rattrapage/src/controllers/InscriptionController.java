package controllers;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.scene.control.*;

import utils.DatabaseUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.Optional;

public class InscriptionController {

    @FXML private TextField cinField;
    @FXML private TextField nomField;
    @FXML private TextField prenomField;
    @FXML private PasswordField passwordField;


    // =======================
    //    VALIDATION + INSERT
    // =======================
    @FXML
    public void validerInscription() {

        String cin = cinField.getText().trim();
        String nom = nomField.getText().trim();
        String prenom = prenomField.getText().trim();
        String pass = passwordField.getText().trim();

        // -------- VALIDATION -------- //
        if (cin.isEmpty() || nom.isEmpty() || prenom.isEmpty() || pass.isEmpty()) {
            showAlert(Alert.AlertType.ERROR, "Champs manquants",
                    "Veuillez remplir tous les champs, y compris le CIN.");
            return;
        }

        if (!cin.matches("\\d+")) {
            showAlert(Alert.AlertType.ERROR, "CIN invalide",
                    "Le CIN doit contenir uniquement des chiffres.");
            return;
        }

        if (cin.length() < 6 || cin.length() > 10) {
            showAlert(Alert.AlertType.ERROR, "Longueur CIN invalide",
                    "Le CIN doit contenir entre 6 et 10 chiffres.");
            return;
        }


        // -------- POPUP CHOIX ROLE -------- //
        Alert choixAlert = new Alert(Alert.AlertType.CONFIRMATION);
        choixAlert.setTitle("Type de compte");
        choixAlert.setHeaderText("Sélectionnez votre type de compte");
        choixAlert.setContentText("Êtes-vous un étudiant ou un enseignant ?");

        ButtonType btnEtudiant = new ButtonType("Étudiant");
        ButtonType btnEnseignant = new ButtonType("Enseignant");

        choixAlert.getButtonTypes().setAll(btnEtudiant, btnEnseignant);

        Optional<ButtonType> resultat = choixAlert.showAndWait();
        if (!resultat.isPresent()) return;

        boolean isEtudiant = resultat.get() == btnEtudiant;


        // -------- INSERTION DATABASE -------- //
        try (Connection conn = DatabaseUtil.getConnection()) {

            if (conn == null) {
                showAlert(Alert.AlertType.ERROR, "Erreur", "Connexion à la base échouée.");
                return;
            }

            PreparedStatement stmt;

            if (isEtudiant) {
                String sql = "INSERT INTO etudiant (cin, nom, prenom, password, classe) VALUES (?, ?, ?, ?, '')";
                stmt = conn.prepareStatement(sql);
            } else {
                String sql = "INSERT INTO enseignant (cin, nom, prenom, password, matiere) VALUES (?, ?, ?, ?, '')";
                stmt = conn.prepareStatement(sql);
            }

            stmt.setString(1, cin);
            stmt.setString(2, nom);
            stmt.setString(3, prenom);
            stmt.setString(4, pass);

            stmt.executeUpdate();


            showAlert(Alert.AlertType.INFORMATION, "Succès",
                    "Votre compte a été créé avec succès !");

            goToLoginPage();

        } catch (Exception e) {
            e.printStackTrace();
            showAlert(Alert.AlertType.ERROR, "Erreur",
                    "Erreur lors de la création du compte : " + e.getMessage());
        }
    }


    // =======================
    //    REDIRECTION LOGIN
    // =======================
    private void goToLoginPage() {
        try {
            Parent root = FXMLLoader.load(getClass().getResource("/views/Login.fxml"));
            Stage window = (Stage) nomField.getScene().getWindow();
            window.setScene(new Scene(root));
            window.centerOnScreen();
        } catch (Exception e) {
            e.printStackTrace();
            showAlert(Alert.AlertType.ERROR, "Erreur",
                    "Impossible de charger la page de connexion.");
        }
    }


    // =======================
    //    ALERT UTILITY
    // =======================
    private void showAlert(Alert.AlertType type, String title, String msg) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(msg);
        alert.showAndWait();
    }
}
