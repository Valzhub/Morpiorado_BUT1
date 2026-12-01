package com.example.projetmorpion;

import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.Label;
import javafx.stage.Stage;
import javafx.event.ActionEvent; // Utilisation de JavaFX ActionEvent, pas AWT

public class ScoreBoardController {

    @FXML
    private Label FirstPlayerScore; // Affiche le nom du joueur ayant le meilleur score

    @FXML
    private Label ScoreOne; // Affiche le score du premier label

    @FXML
    private Label ScoreTwo; // Affiche le score du second label

    @FXML
    private Label SecondPlayerScore; // Affiche le nom du joueur avec le second score

    private int score1; // Stocke temporairement un score pour comparaison
    private int score2;

    // Initialise les scores
    public void setScore(String playerOneScore, String playerTwoScore) {
        score1 = Integer.parseInt(ScoreTwo.getText());
        score2 = Integer.parseInt(ScoreOne.getText());
        ScoreOne.setText(playerTwoScore); // Mise à jour des labels avec les nouveaux scores
        ScoreTwo.setText(playerOneScore);
    }

    // Définit les noms
    public void setNames(String playerOneName, String playerTwoName) {
        FirstPlayerScore.setText(playerOneName); // Nom du Sheriff
        SecondPlayerScore.setText(playerTwoName); // Nom du bandit
    }

    @FXML
        // Ferme la fenêtre du scoreboard
    void OnClickBack(ActionEvent event) {
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.close();
    }
}
