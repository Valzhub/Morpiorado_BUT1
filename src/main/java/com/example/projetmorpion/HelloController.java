package com.example.projetmorpion;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.stage.StageStyle;

import java.io.IOException;

public class HelloController {

    public Stage mainStage;

    @FXML
    private TextField PlayerOne;

    @FXML
    private TextField PlayerTwo;

    @FXML
    void OnClickExit(ActionEvent event) {
        System.exit(0); // Ferme complètement l'application
    }

    @FXML
    void OnClickWhoStart(ActionEvent event) throws IOException {
        // Création d'une nouvelle fenêtre sans bordure pour choisir qui commence
        Stage WhoStart = new Stage(StageStyle.UNDECORATED);
        Stage parentStage = (Stage) ((Node) event.getSource()).getScene().getWindow();

        // Définition de la fenêtre comme modale (bloque l'interaction avec la fenêtre principale)
        WhoStart.setTitle("Morpiorado OrdreDePassage");
        WhoStart.initModality(Modality.WINDOW_MODAL);
        WhoStart.initOwner(parentStage);

        // Chargement du fichier FXML de la fenêtre "WhoStarting"
        FXMLLoader fxmlLoaderWhoStarting = new FXMLLoader(HelloApplication.class.getResource("WhoStarting.fxml"));
        Scene scenejeux = new Scene(fxmlLoaderWhoStarting.load());

        // Récupération du contrôleur associé à la fenêtre "WhoStarting"
        WhoStartController whoStartController = fxmlLoaderWhoStarting.getController();

        // Transmission des noms des joueurs à la fenêtre "WhoStarting"
        String playerOneName = PlayerOne.getText();
        String playerTwoName = PlayerTwo.getText();
        whoStartController.setNames(playerOneName, playerTwoName);

        WhoStart.setScene(scenejeux);
        WhoStart.showAndWait(); // Attend que la fenêtre "WhoStarting" soit fermée avant de continuer

        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.close();

        mainStage.close(); // Ferme la fenêtre principale après la sélection
    }

    @FXML
    void OnClickHelp(ActionEvent event) throws IOException {
        // Création et affichage de la fenêtre d'aide
        Stage help = new Stage();
        FXMLLoader fxmlLoaderHelp = new FXMLLoader(HelloApplication.class.getResource("help.fxml"));
        help.setTitle("Aide");
        Scene scenejeux = new Scene(fxmlLoaderHelp.load());
        help.setScene(scenejeux);

        help.show(); // Affiche la fenêtre d’aide
    }
}
