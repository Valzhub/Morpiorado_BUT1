package com.example.projetmorpion;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.stage.Stage;

public class HelpController {

    @FXML
    private void OnClickExit(ActionEvent event) {
        // Ferme la fenêtre actuelle (retour)
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.close();
    }
}