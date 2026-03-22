package org.example.controllers;


import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import org.example.App;

import java.io.IOException;

public class MenuController {

    public void openPostScreen() throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(App.class.getResource("/views/postBook.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 600, 600);
        App.getCentralStage().setTitle("POST");
        App.getCentralStage().setScene(scene);
        App.getCentralStage().show();
    }

    public void openGetByIdScreen() throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(App.class.getResource("/views/getByIdBook.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 600, 600);
        App.getCentralStage().setTitle("GET by ID");
        App.getCentralStage().setScene(scene);
        App.getCentralStage().show();
    }

    public void openGetAllScreen() throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(App.class.getResource("/views/getAll.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 600, 600);
        App.getCentralStage().setTitle("GET all");
        App.getCentralStage().setScene(scene);
        App.getCentralStage().show();
    }

}

