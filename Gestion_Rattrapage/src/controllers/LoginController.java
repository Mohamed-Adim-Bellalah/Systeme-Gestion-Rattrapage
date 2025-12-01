package controllers;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import utils.DatabaseUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class LoginController {

    @FXML private TextField cinField;        // FIXED
    @FXML private PasswordField passwordField;
    @FXML private Button loginButton;
    @FXML private Hyperlink goToRegisterLink;

    @FXML
    private void initialize() {
        loginButton.setOnAction(this::handleLogin);
        passwordField.setOnAction(this::handleLogin);
        goToRegisterLink.setOnAction(this::handleRegisterLink);
    }

    private void handleLogin(ActionEvent event) {
        String cin = cinField.getText().trim();   // FIXED
        String password = passwordField.getText().trim();

        if (cin.isEmpty() || password.isEmpty()) {
            showAlert(Alert.AlertType.ERROR, "Erreur", "Veuillez remplir tous les champs.");
            return;
        }

        try (Connection conn = DatabaseUtil.getConnection()) {
            if (conn == null) {
                showAlert(Alert.AlertType.ERROR, "Erreur", "Impossible de se connecter à la base.");
                return;
            }

            String fxmlPath = authenticateUser(conn, cin, password);

            if (fxmlPath != null) {
                redirectToDashboard(fxmlPath);
            } else {
                showAlert(Alert.AlertType.ERROR, "Échec", "CIN ou mot de passe incorrect.");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private String authenticateUser(Connection conn, String cin, String password) throws Exception {

        // ---- ENSEIGNANT ----
        String q1 = "SELECT cin FROM enseignant WHERE cin = ? AND password = ?";
        try (PreparedStatement stmt = conn.prepareStatement(q1)) {
            stmt.setString(1, cin);
            stmt.setString(2, password);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next())
                    return "/views/dashboard_enseignant.fxml";
            }
        }

        // ---- ETUDIANT ----
        String q2 = "SELECT cin FROM etudiant WHERE cin = ? AND password = ?";
        try (PreparedStatement stmt = conn.prepareStatement(q2)) {
            stmt.setString(1, cin);
            stmt.setString(2, password);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next())
                    return "/views/dashboard_etudiant.fxml";
            }
        }

        return null;
    }

    private void redirectToDashboard(String fxmlPath) {
        try {
            Parent root = FXMLLoader.load(getClass().getResource(fxmlPath));
            Stage stage = (Stage) cinField.getScene().getWindow();   // FIXED
            stage.setScene(new Scene(root));
            stage.centerOnScreen();
        } catch (Exception e) {
            e.printStackTrace();
            showAlert(Alert.AlertType.ERROR, "Erreur", "Impossible de charger le tableau de bord.");
        }
    }

    private void handleRegisterLink(ActionEvent event) {
        switchScene("/views/Inscription.fxml");
    }

    private void switchScene(String fxmlPath) {
        try {
            Parent root = FXMLLoader.load(getClass().getResource(fxmlPath));
            Stage stage = (Stage) cinField.getScene().getWindow();   // FIXED
            stage.setScene(new Scene(root));
            stage.centerOnScreen();
        } catch (Exception e) {
            e.printStackTrace();
            showAlert(Alert.AlertType.ERROR, "Erreur", "Impossible de charger la scène.");
        }
    }

    private void showAlert(Alert.AlertType type, String title, String msg) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(msg);
        alert.showAndWait();
    }
}
