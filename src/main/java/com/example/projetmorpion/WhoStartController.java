package com.example.projetmorpion;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.stage.StageStyle;
import java.util.Random;


import java.io.IOException;

public class WhoStartController {

    @FXML
    private Button CloseButton;

    @FXML
    private Label NameOne;

    @FXML
    private Label NameTwo;

    // Méthode pour définir les noms des joueurs dans l'interface
    public void setNames(String playerOne, String playerTwo) {
        NameOne.setText(playerOne);
        NameTwo.setText(playerTwo);
    }

    @FXML
    void OnClickLancer(ActionEvent event) throws IOException {
        // Création d'une nouvelle fenêtre de jeu sans bordure
        Stage Jouer = new Stage(StageStyle.UNDECORATED);

        // Chargement de la vue "jeux.fxml"
        FXMLLoader fxmlLoaderJeux = new FXMLLoader(HelloApplication.class.getResource("jeux.fxml"));
        Scene scenejeux = new Scene(fxmlLoaderJeux.load());
        Jouer.setScene(scenejeux);
        Jouer.setTitle("Morpiorado Jeux");

        // Passage des noms des joueurs et du joueur qui commence au contrôleur du jeu
        JeuxController jeuxController = fxmlLoaderJeux.getController();
        jeuxController.setNames(NameOne.getText(), NameTwo.getText());
        jeuxController.setFirstName(PlayerFirst.getText());

        // Fermeture de la fenêtre actuelle
        Stage currentStage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        currentStage.close();

        Jouer.show(); // Affichage de la fenêtre de jeu
    }

    // Label temporaire pour stocker le nom du joueur qui commence
    Label PlayerFirst = new Label();

    @FXML
    void OnClickPlayerOne(ActionEvent event) {
        // Définit le joueur 1 comme celui qui commence
        PlayerFirst.setText(NameOne.getText());
    }

    @FXML
    void OnClickPlayerTwo(ActionEvent event) {
        // Définit le joueur 2 comme celui qui commence
        PlayerFirst.setText(NameTwo.getText());
    }

    @FXML
    void OnClickRandom(ActionEvent event) {
        // Choix aléatoire entre les deux joueurs
        Random rand = new Random();
        int randum = rand.nextInt(2);
        if (randum == 0) {
            PlayerFirst.setText(NameOne.getText());
        } else {
            PlayerFirst.setText(NameTwo.getText());
        }
    }
}

