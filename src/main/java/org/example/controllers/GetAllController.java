package org.example.controllers;

import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import org.example.models.Book;
import org.example.services.BookService;

import java.util.List;


public class GetAllController {

    @FXML
    private Label welcomeText;

    @FXML
    private TableView<Book> bookTable;

    @FXML
    private TableColumn<Book, String> titleColumn;

    @FXML
    private TableColumn<Book, String> authorColumn;

    @FXML
    public void initialize() {
        titleColumn.setCellValueFactory(new PropertyValueFactory<>("title"));
        authorColumn.setCellValueFactory(new PropertyValueFactory<>("author"));
    }

    @FXML
    public void GetAllController() {
        welcomeText.setText("Welcome to JavaFX Application!");
        try {
            BookService book_service = new BookService();
            List<Book> books = book_service.getAll();
            bookTable.setItems(FXCollections.observableArrayList(books));
        }
        catch (Exception e) {
            e.printStackTrace();
            welcomeText.setText("Error fetching book data!");
        }
    }


}
