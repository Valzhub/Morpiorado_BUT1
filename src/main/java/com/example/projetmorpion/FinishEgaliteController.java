package com.example.projetmorpion;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.stage.StageStyle;

import java.io.IOException;

public class FinishEgaliteController {

    @FXML
    private Label PlayerOne = new Label();  // Nom du joueur 1 affiché
    private Label PlayerTwo = new Label();  // Nom du joueur 2 affiché

    @FXML
    private Label PlayerScoreOne = new Label();  // Score du joueur 1
    private Label PlayerScoreTwo = new Label();  // Score du joueur 2

    @FXML
    void OnClickQuitter(ActionEvent event) {
        System.exit(0);  // Quitte l'application immédiatement
    }

    private JeuxController jeuxController;  // Référence au contrôleur principal du jeu

    public void setJeuxController(JeuxController controller) {
        this.jeuxController = controller;  // Permet d'accéder aux méthodes du jeu
    }

    @FXML
    // Initialise les scores dans la fenêtre d'égalité
    public void setScore(String playerOneScore, String playerTwoScore) {
        PlayerScoreOne.setText(playerOneScore);
        PlayerScoreTwo.setText(playerTwoScore);
    }

    @FXML
    // Initialise les noms des joueurs dans la fenêtre d'égalité
    public void setNamesEgalite(String playerOneName, String playerTwoName) {
        PlayerOne.setText(playerOneName);
        PlayerTwo.setText(playerTwoName);
    }

    @FXML
    void OnClickRejouer(ActionEvent event) throws IOException {
        if (jeuxController != null) {
            jeuxController.JusterRejouer();  // Relance une nouvelle manche
        }
        // Ferme la fenêtre actuelle
        Stage currentStage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        currentStage.close();
    }

    @FXML
    void OnClickBoard(ActionEvent event) throws IOException {
        // Ouvre la fenêtre du tableau des scores
        Stage ScoreBoard = new Stage(StageStyle.UNDECORATED);
        FXMLLoader fxmlLoaderScore = new FXMLLoader(HelloApplication.class.getResource("ScoreBoard.fxml"));
        Scene scenejeux = new Scene(fxmlLoaderScore.load());
        ScoreBoard.setScene(scenejeux);


        // Récupère le contrôleur du tableau et passe les données
        ScoreBoardController scoreController = fxmlLoaderScore.getController();
        scoreController.setNames(PlayerOne.getText(), PlayerTwo.getText());
        scoreController.setScore(PlayerScoreOne.getText(), PlayerScoreTwo.getText());
        ScoreBoard.setTitle("Morpiorado Tableau des scores");
        ScoreBoard.show();  // Affiche le tableau des scores
    }
}