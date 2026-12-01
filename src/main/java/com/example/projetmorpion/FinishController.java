package com.example.projetmorpion;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.stage.Modality;
import javafx.stage.Stage;

import javafx.event.ActionEvent;
import javafx.stage.StageStyle;

import java.io.IOException;

public class FinishController {
    @FXML
    private Label WinnerScore; // Affiche le score du gagnant

    @FXML
    private Label winnerLabel; // Affiche le nom du gagnant

    @FXML
    private Label PlayerOne = new Label(); // Label pour nom du Joueur 1

    private Label PlayerTwo = new Label(); // Label pour nom du Joueur 2

    private Label PlayerScoreOne = new Label(); // Score Joueur 1

    private Label PlayerScoreTwo = new Label(); // Score Joueur 2

    // Définit le nom du gagnant
    public void setWinner(String winner) {
        winnerLabel.setText(winner);
    }

    // Définit le score affiché pour le gagnant
    public void setScore(String score) {
        WinnerScore.setText(score);
    }

    @FXML
    void OnClickQuitter(ActionEvent event) {
        System.exit(0); // Quitte l'application
    }

    private JeuxController jeuxController; // Référence vers le contrôleur du jeu

    public void setJeuxController(JeuxController controller) {
        this.jeuxController = controller; // Permet de relancer une partie
    }

    @FXML
    // Initialise les scores des deux joueurs
    public void setScore(String playerOneScore, String playerTwoScore) {
        PlayerScoreOne.setText(playerOneScore);
        PlayerScoreTwo.setText(playerTwoScore);
    }

    @FXML
    // Initialise les noms des deux joueurs
    public void setNames(String playerOneName, String playerTwoName) {
        PlayerOne.setText(playerOneName);
        PlayerTwo.setText(playerTwoName);
    }

    @FXML
    void OnClickRejouer(ActionEvent event) throws IOException {
        if (jeuxController != null) {
            jeuxController.JusterRejouer(); // Réinitialise le jeu via le controller principal
        }
        Stage currentStage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        currentStage.close(); // Ferme la fenêtre de fin
    }

    @FXML
    void OnClickBoard(ActionEvent event) throws IOException {
        Stage ScoreBoard = new Stage(StageStyle.UNDECORATED);
        FXMLLoader fxmlLoaderScore = new FXMLLoader(HelloApplication.class.getResource("ScoreBoard.fxml"));
        Scene scenejeux = new Scene(fxmlLoaderScore.load());
        ScoreBoard.setScene(scenejeux);

        ScoreBoardController scoreController = fxmlLoaderScore.getController();

        // Passe les noms et scores actuels au tableau de scores
        scoreController.setNames(PlayerOne.getText(), PlayerTwo.getText());
        scoreController.setScore(PlayerScoreOne.getText(), PlayerScoreTwo.getText());
        ScoreBoard.setTitle("Morpiorado Tableau des scores");

        ScoreBoard.show(); // Affiche le tableau de scores
    }
}
