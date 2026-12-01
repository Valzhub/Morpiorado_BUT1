package com.example.projetmorpion;

import javafx.animation.PauseTransition;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.stage.Stage;
import javafx.stage.StageStyle;
import javafx.util.Duration;

import java.io.IOException;

// Contrôleur principal du jeu de morpion
public class JeuxController {

    // Images des symboles du jeu
    private final Image imageSheriff = new Image(getClass().getResourceAsStream("SheriffCase.png"));
    private final Image imageBandit  = new Image(getClass().getResourceAsStream("BanditCase.png"));

    // État de la partie
    private boolean partieFinit = false;
    private boolean[] casesJouees = new boolean[9];

    // Éléments de l'interface utilisateur

    @FXML private Label AuTourDe;
    @FXML private Label AuTourDeSymbole;

    @FXML Label SauvegardeAuTourDe = new Label();
    @FXML Label SauvegardeAuTourDeFirst = new Label();

    @FXML private Label NameOneGame;
    @FXML private Label NameTwoGame;

    private int ScoreCumules1 = 0;
    private int ScoreCumules2 = 0;

    @FXML private Label ScorePlayerOne;
    @FXML private Label ScorePlayerTwo;

    // Suivi des gagnants
    boolean WinPlayerOne = false;
    boolean WinPlayerTwo = false;

    // Les cases du jeu
    @FXML private Label Case1, Case2 ,Case3 ,Case4 ,Case5 ,Case6 ,Case7 ,Case8 ,Case9;

    // Définit les noms des joueurs
    public void setNames(String playerOneName, String playerTwoName) {
        NameOneGame.setText(playerOneName);
        NameTwoGame.setText(playerTwoName);
    }

    // Méthode appelée lorsqu'une case est cliquée
    @FXML
    void CaseEstCliquer(ActionEvent event, Label caseNoter, int caseIndice) throws IOException {
        if (casesJouees[caseIndice]) return;

        boolean auTourX = AuTourDe.getText().equals(NameOneGame.getText());

        caseNoter.setText(auTourX ? "X" : "O");
        caseNoter.setStyle("-fx-text-fill: transparent;");

        // Ajout de l'image correspondante au symbole
        ImageView symboleView = new ImageView(auTourX ? imageSheriff : imageBandit);
        symboleView.setFitWidth(70);
        symboleView.setFitHeight(70);
        caseNoter.setGraphic(symboleView);

        caseNoter.setMouseTransparent(true);
        casesJouees[caseIndice] = true;
        caseNoter.setUserData(auTourX ? "X" : "O");

        // Mise à jour du joueur actif
        if (auTourX) {
            AuTourDe.setText(NameTwoGame.getText());
            ImageView img = new ImageView(imageBandit);
            img.setFitWidth(40);
            img.setFitHeight(40);
            AuTourDeSymbole.setText("");
            AuTourDeSymbole.setGraphic(img);
        } else {
            AuTourDe.setText(NameOneGame.getText());
            ImageView img = new ImageView(imageSheriff);
            img.setFitWidth(40);
            img.setFitHeight(40);
            AuTourDeSymbole.setText("");
            AuTourDeSymbole.setGraphic(img);
        }

        VictoryCondition();
    }

    // Méthodes pour gérer les clics sur chaque case
    @FXML void OnClick1(ActionEvent event) throws IOException { CaseEstCliquer(event, Case1, 0); }
    @FXML void OnClick2(ActionEvent event) throws IOException { CaseEstCliquer(event, Case2, 1); }
    @FXML void OnClick3(ActionEvent event) throws IOException { CaseEstCliquer(event, Case3, 2); }
    @FXML void OnClick4(ActionEvent event) throws IOException { CaseEstCliquer(event, Case4, 3); }
    @FXML void OnClick5(ActionEvent event) throws IOException { CaseEstCliquer(event, Case5, 4); }
    @FXML void OnClick6(ActionEvent event) throws IOException { CaseEstCliquer(event, Case6, 5); }
    @FXML void OnClick7(ActionEvent event) throws IOException { CaseEstCliquer(event, Case7, 6); }
    @FXML void OnClick8(ActionEvent event) throws IOException { CaseEstCliquer(event, Case8, 7); }
    @FXML void OnClick9(ActionEvent event) throws IOException { CaseEstCliquer(event, Case9, 8); }

    // Détermine qui commence la partie
    public void setFirstName(String Player){
        AuTourDe.setText(Player);
        ImageView img = new ImageView(Player.equals(NameOneGame.getText()) ? imageSheriff : imageBandit);
        img.setFitWidth(40);
        img.setFitHeight(40);
        AuTourDeSymbole.setText("");
        AuTourDeSymbole.setGraphic(img);
        SauvegardeAuTourDe.setText(Player);
        SauvegardeAuTourDeFirst.setText(Player);
    }

    // Animation de fin lorsqu'une ligne est gagnante
    private void animationDeFin(Label[] winningCases) {
        for (int i = 0; i < winningCases.length; i++) {
            final int index = i;
            PauseTransition pause = new PauseTransition(Duration.seconds(0.30 * (index + 1)));
            pause.setOnFinished(e -> {
                Image image = new Image(getClass().getResource("ImpactDeBalle.png").toExternalForm());
                ImageView imageView = new ImageView(image);
                imageView.setFitWidth(85);
                imageView.setFitHeight(85);
                winningCases[index].setGraphic(imageView);
                winningCases[index].setText("");
            });
            pause.play();
        }
    }

    // Vérifie les conditions de victoire ou d'égalité
    @FXML
    public void VictoryCondition() throws IOException {
        if (partieFinit) {
            AffichageFinalEgalite();
            return;
        }

        Label[][] lignes = {
                { Case1, Case2, Case3 },
                { Case4, Case5, Case6 },
                { Case7, Case8, Case9 },
                { Case1, Case4, Case7 },
                { Case2, Case5, Case8 },
                { Case3, Case6, Case9 },
                { Case1, Case5, Case9 },
                { Case3, Case5, Case7 }
        };

        for (Label[] ligne : lignes) {
            String t0 = ligne[0].getText();
            if (!t0.isEmpty() && t0.equals(ligne[1].getText()) && t0.equals(ligne[2].getText())) {
                boolean estX = t0.equals("X");
                if (estX) {
                    WinPlayerOne = true;
                    ScoreCumules1++;
                    ScorePlayerOne.setText(String.valueOf(ScoreCumules1));
                } else {
                    WinPlayerTwo = true;
                    ScoreCumules2++;
                    ScorePlayerTwo.setText(String.valueOf(ScoreCumules2));
                }
                animationDeFin(ligne);
                partieFinit = true;
                AffichageFinal();
                return;
            }
        }

        AffichageFinalEgalite();
    }

    // Affiche la fenêtre d'aide
    @FXML
    void OnClickHelp(ActionEvent event) throws IOException {
        Stage help = new Stage();
        FXMLLoader fxmlLoaderHelp = new FXMLLoader(HelloApplication.class.getResource("help.fxml"));
        help.setTitle("Aide");
        Scene scenejeux = new Scene(fxmlLoaderHelp.load());
        help.setScene(scenejeux);
        help.show();
    }

    // Affichage de la fin de partie (victoire)
    @FXML
    public void AffichageFinal() throws IOException {
        FXMLLoader fxmlLoaderFinish = new FXMLLoader(HelloApplication.class.getResource("finish.fxml"));
        Scene scene = new Scene(fxmlLoaderFinish.load());
        FinishController controller = fxmlLoaderFinish.getController();
        controller.setJeuxController(this);

        String winner = (WinPlayerOne) ? NameOneGame.getText() : NameTwoGame.getText();
        String score = winner.equals(NameOneGame.getText()) ? ScorePlayerOne.getText() : ScorePlayerTwo.getText();
        controller.setWinner(winner);
        controller.setScore(score);
        controller.setNames(NameOneGame.getText(), NameTwoGame.getText());
        controller.setScore(ScorePlayerOne.getText(), ScorePlayerTwo.getText());


        PauseTransition pause = new PauseTransition(Duration.seconds(1.2));
        pause.setOnFinished(e -> {
            Stage finishStage = new Stage(StageStyle.UNDECORATED);
            finishStage.setTitle("Morpiorado Victorieux");
            finishStage.setScene(scene);
            finishStage.show();
        });
        pause.play();
        partieFinit = true;
    }

    // Affichage de la fin de partie en cas d'égalité
    public void AffichageFinalEgalite() throws IOException {
        if (!Case1.getText().equals("") && !Case2.getText().equals("") && !Case3.getText().equals("") &&
                !Case4.getText().equals("") && !Case5.getText().equals("") && !Case6.getText().equals("") &&
                !Case7.getText().equals("") && !Case8.getText().equals("") && !Case9.getText().equals("")) {

            if (!WinPlayerOne && !WinPlayerTwo) {
                FXMLLoader fxmlLoaderFinishEgalite = new FXMLLoader(HelloApplication.class.getResource("finishEgalite.fxml"));
                Scene scene = new Scene(fxmlLoaderFinishEgalite.load());
                FinishEgaliteController controller = fxmlLoaderFinishEgalite.getController();

                controller.setJeuxController(this);
                Stage finishEgaliteStage = new Stage(StageStyle.UNDECORATED);

                finishEgaliteStage.setTitle("Morpiorado Egalitaire");
                finishEgaliteStage.setScene(scene);
                finishEgaliteStage.show();

                controller.setNamesEgalite(NameOneGame.getText(), NameTwoGame.getText());
                controller.setScore(ScorePlayerOne.getText(), ScorePlayerTwo.getText());
            }
        }
    }

    // Réinitialise uniquement la grille (sans réinitialiser les scores)
    @FXML
    void JusterRejouer() throws IOException {
        // Réinitialisation des cases
        Case1.setText(""); Case2.setText(""); Case3.setText(""); Case4.setText("");
        Case5.setText(""); Case6.setText(""); Case7.setText(""); Case8.setText(""); Case9.setText("");

        Case1.setGraphic(null); Case2.setGraphic(null); Case3.setGraphic(null);
        Case4.setGraphic(null); Case5.setGraphic(null); Case6.setGraphic(null);
        Case7.setGraphic(null); Case8.setGraphic(null); Case9.setGraphic(null);

        // Changement du joueur qui commence
        if (SauvegardeAuTourDe.getText().equals(NameOneGame.getText())) {
            AuTourDe.setText(NameTwoGame.getText());
            ImageView img = new ImageView(imageBandit);
            img.setFitWidth(40);
            img.setFitHeight(40);
            AuTourDeSymbole.setText("");
            AuTourDeSymbole.setGraphic(img);
            SauvegardeAuTourDe.setText(NameTwoGame.getText());
        } else {
            AuTourDe.setText(NameOneGame.getText());
            ImageView img = new ImageView(imageSheriff);
            img.setFitWidth(40);
            img.setFitHeight(40);
            AuTourDeSymbole.setText("");
            AuTourDeSymbole.setGraphic(img);
            SauvegardeAuTourDe.setText(NameOneGame.getText());
        }

        for(int i = 0; i < 9; i++)
            casesJouees[i] = false;

        Case1.setDisable(false); Case2.setDisable(false); Case3.setDisable(false);
        Case4.setDisable(false); Case5.setDisable(false); Case6.setDisable(false);
        Case7.setDisable(false); Case8.setDisable(false); Case9.setDisable(false);

        WinPlayerTwo = false; WinPlayerOne = false;
        partieFinit = false;
    }

    // Réinitialise entièrement le jeu (grille + scores)
    @FXML
    void OnClickRenit(ActionEvent event) throws IOException {
        ScoreCumules1 = 0; ScoreCumules2 = 0;

        Case1.setText(""); Case2.setText(""); Case3.setText(""); Case4.setText("");
        Case5.setText(""); Case6.setText(""); Case7.setText(""); Case8.setText(""); Case9.setText("");
        ScorePlayerOne.setText("0"); ScorePlayerTwo.setText("0");

        WinPlayerOne = false; WinPlayerTwo = false;
        AuTourDe.setText(SauvegardeAuTourDeFirst.getText());

        ImageView img = new ImageView(SauvegardeAuTourDeFirst.getText().equals(NameOneGame.getText()) ? imageSheriff : imageBandit);
        img.setFitWidth(15);
        img.setFitHeight(15);
        AuTourDeSymbole.setText("");
        AuTourDeSymbole.setGraphic(img);

        for(int i = 0; i < 9; i++)
            casesJouees[i] = false;

        Case1.setDisable(false); Case2.setDisable(false); Case3.setDisable(false);
        Case4.setDisable(false); Case5.setDisable(false); Case6.setDisable(false);
        Case7.setDisable(false); Case8.setDisable(false); Case9.setDisable(false);
    }

    // Ferme l'application
    @FXML
    void OnClickClose(ActionEvent event){
        System.exit(0);
    }
}
