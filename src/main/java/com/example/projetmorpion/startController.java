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

public class startController {
    public Stage mainStage;

        @FXML
        void OnClick1Joueur(ActionEvent event) throws IOException {
            // Non configuré
        }

        @FXML
        void OnClickJoueur2(ActionEvent event) throws IOException {
            // Création d'une nouvelle fenêtre sans bordure pour le mode 2 joueurs
            Stage deuxJoueur = new Stage(StageStyle.UNDECORATED);

            // Chargement de la vue "hello-view.fxml" pour saisir les noms des joueurs
            FXMLLoader fxmlLoaderJeux = new FXMLLoader(HelloApplication.class.getResource("hello-view.fxml"));
            deuxJoueur.setTitle("Morpiorado Joueur");
            Scene scenejeux = new Scene(fxmlLoaderJeux.load());
            deuxJoueur.setScene(scenejeux);

            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.close();

            deuxJoueur.show(); // Affiche la fenêtre de configuration des joueurs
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

