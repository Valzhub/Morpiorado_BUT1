package com.example.projetmorpion;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class HelloApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("start.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        stage.setTitle("Morpiorado Accueil");
        stage.setScene(scene);

       startController controller = (startController) fxmlLoader.getController();
        controller.mainStage = stage;

        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}