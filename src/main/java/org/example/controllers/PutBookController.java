package org.example.controllers;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.TextField;
import org.example.models.Book;
import org.example.services.BookService;

public class PutBookController {

    @FXML
    private TextField bookTitle;
    @FXML
    private TextField bookAuthor;

    private Book bookToUpdate;

    @FXML
    public void sendPutRequest() {
        try {
            if (bookTitle.getText().isEmpty() || bookAuthor.getText().isEmpty()) {
                throw new Exception("Please fill all the fields");
            }

            //updates
            bookToUpdate.setTitle(bookTitle.getText());
            bookToUpdate.setAuthor(bookAuthor.getText());

            BookService bookService = new BookService();
            bookService.update(bookToUpdate.getId(), bookToUpdate);

            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Success!");
            alert.setHeaderText("Record saved successfully");
            alert.setContentText('"' + bookToUpdate.getTitle() + '"' + " written by " + bookToUpdate.getAuthor() + " successfully updated!");
            alert.showAndWait();

        } catch (Exception e) {
            e.printStackTrace();
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error Dialog");
            alert.setHeaderText("The book could not be updated!");
            alert.setContentText(e.getMessage());
            alert.showAndWait();
        }
    }


    public void setBook(Book book) {
        this.bookToUpdate = book;
    }

    public void fillBookFields() {
        bookTitle.setText(bookToUpdate.getTitle());
        bookAuthor.setText(bookToUpdate.getAuthor());
    }
}