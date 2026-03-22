package org.example.controllers;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.TextField;
import org.example.models.Book;
import org.example.services.BookService;


public class PostBookController {

    @FXML
    private TextField bookTitle;
    @FXML
    private TextField bookAuthor;


    public void sendPostRequest() {

        try {

            if(bookTitle.getText().isEmpty() || bookAuthor.getText().isEmpty()) {
                throw new Exception("Please fill all the fields");
            }

            Book newBook = new Book();
            newBook.setTitle(bookTitle.getText());
            newBook.setAuthor(bookAuthor.getText());

            BookService bookService = new BookService();
            bookService.create(newBook);

            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Success!");
            alert.setHeaderText("The book was successfully posted!");
            alert.setContentText('"' + newBook.getTitle() + '"' + " written by " + newBook.getAuthor() + " successfully save!");

            alert.showAndWait();
        }
        catch (Exception e) {
            e.printStackTrace();
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error Dialog");
            alert.setHeaderText("The book could not be posted!");
            alert.setContentText(e.getMessage());

            alert.showAndWait();
        }
    }

}
