package org.example.controllers;

import com.fasterxml.jackson.databind.ObjectMapper;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.TextField;
import org.example.models.Book;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class GetByIdController {

    @FXML
    private TextField bookIdTextField;

    @FXML
    private TextField bookTitleTextField;

    @FXML
    private TextField bookAuthorTextField;

    @FXML
    protected void fetchSingleBookPiece() {
        final String URL_BASE = "http://localhost:8080/api/book";
        final ObjectMapper objectMapper = new ObjectMapper();
        String bookCode = bookIdTextField.getText();

        try {
            HttpClient client = HttpClient.newHttpClient();

            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(URL_BASE + "/" + bookCode))
                    .header("Accept", "application/json")
                    .GET()
                    .build();

            HttpResponse<String> response =
                    client.send(request, HttpResponse.BodyHandlers.ofString());

            Book book = objectMapper.readValue(response.body(), Book.class);

            System.out.println("Book details: " + book);

            bookTitleTextField.setText(book.getTitle());
            bookAuthorTextField.setText(String.valueOf(book.getAuthor()));

        } catch (Exception e) {
            e.printStackTrace();
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error Dialog");
            alert.setHeaderText("The Book could not be fetched!");
            alert.setContentText("The ID you entered (" + bookCode + ") is invalid!");

            alert.showAndWait();
        }
    }


}
