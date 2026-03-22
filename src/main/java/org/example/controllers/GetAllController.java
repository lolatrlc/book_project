package org.example.controllers;

import javafx.beans.binding.Bindings;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.AnchorPane;
import org.example.App;
import org.example.models.Book;
import org.example.services.BookService;

import java.io.IOException;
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

        //menu contextuel sur chaque ligne
        bookTable.setRowFactory(tableView -> {
            final TableRow<Book> row = new TableRow<>();
            final ContextMenu rowMenu = new ContextMenu();
            MenuItem updateItem = new MenuItem("Update");

            updateItem.setOnAction(event -> {
                Book book = row.getItem();
                openUpdateScreen(book);
            });

            rowMenu.getItems().add(updateItem);

            MenuItem deleteItem = new MenuItem("Delete");
            deleteItem.setOnAction(event -> {
                Book book = row.getItem();

                Alert confirmation = new Alert(Alert.AlertType.CONFIRMATION);
                confirmation.setTitle("Delete Book");
                confirmation.setHeaderText("Are you sure you want to delete this record?");
                confirmation.setContentText(book.getTitle() + " by " + book.getAuthor());

                confirmation.showAndWait().ifPresent(response -> {
                    if (response == ButtonType.OK) {
                        try {
                            BookService bookService = new BookService();
                            bookService.delete(book.getId());
                            bookTable.getItems().remove(book);

                            Alert success = new Alert(Alert.AlertType.INFORMATION);
                            success.setTitle("Success!");
                            success.setHeaderText("Book deleted successfully!");
                            success.setContentText(book.getTitle() + " was deleted.");
                            success.showAndWait();
                        } catch (Exception e) {
                            e.printStackTrace();
                            Alert error = new Alert(Alert.AlertType.ERROR);
                            error.setTitle("Error Dialog");
                            error.setHeaderText("The book could not be deleted!");
                            error.setContentText("Please try again.");
                            error.showAndWait();
                        }
                    }
                });
            });
            rowMenu.getItems().add(deleteItem);

            // Menu visible seulement sur les lignes non-vides
            row.contextMenuProperty().bind(
                    Bindings.when(row.emptyProperty())
                            .then((ContextMenu) null)
                            .otherwise(rowMenu)
            );
            return row;
        });
    }

    private void openUpdateScreen(Book book) {
        FXMLLoader loader = new FXMLLoader();
        loader.setLocation(App.class.getResource("/views/putBook.fxml"));
        try {
            Parent parent = (AnchorPane) loader.load();
            Scene scene = new Scene(parent, 600, 600);
            App.getCentralStage().setScene(scene);
            PutBookController controller = loader.getController();
            controller.setBook(book);
            App.getCentralStage().show();
            controller.fillBookFields();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @FXML
    public void GetAllController() {
        welcomeText.setText("Welcome to the Book Management Application!");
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
