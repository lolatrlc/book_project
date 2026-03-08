package org.example;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;

public class App extends Application {

    private static Stage centralStage;

    @Override
    public void start(Stage stage) throws IOException {
        centralStage = stage;
        FXMLLoader fxmlLoader = new FXMLLoader(App.class.getResource("/views/getAll.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 600, 600);
        stage.setTitle("Hello!");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }

    public static Stage getCentralStage() {
        return centralStage;
    }

}