package org.example.services;

import org.example.models.Book;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class BookService {
    private static final String URL_BASE = "http://localhost:8080/api/book";
    private final ObjectMapper objectMapper = new ObjectMapper(); //Permet de convertir reponse en objet

    public List<Book> getAll() throws Exception {
            //Java HTTP
            HttpClient client = HttpClient.newHttpClient();
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(URL_BASE))
                    .GET().build();

            HttpResponse<String> response = client.send(request,
                    HttpResponse.BodyHandlers.ofString());

            Book[] booksArray = objectMapper.readValue(response.body(), Book[].class);

            for (Book book : booksArray) {
                System.out.println(book);
            }

            //Recup of response in good format (Jackson lit JSON et conv en tableau, puis on transforme en liste --> car jackson conv facilement json array en tableau java)
            List<Book> books = Arrays.asList(booksArray);

            return books;
        }


    public Book getById(Long id) throws Exception {

            HttpClient client = HttpClient.newHttpClient();
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(URL_BASE + "/" + id))
                    .GET().build();

            HttpResponse<String> response = client.send(request,
                    HttpResponse.BodyHandlers.ofString());

            Book book = objectMapper.readValue(response.body(), Book.class);

            return book;

    }


    public Book create(Book book) throws Exception {

            String book_json = objectMapper.writeValueAsString(book);

            HttpClient client = HttpClient.newHttpClient();
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(URL_BASE))
                    .header("Content-Type", "application/json")
                    .POST(HttpRequest.BodyPublishers.ofString(book_json)).build();

            HttpResponse<String> response = client.send(request,
                    HttpResponse.BodyHandlers.ofString());

            Book book_obj = objectMapper.readValue(response.body(), Book.class);

            return book_obj;
    }

    public Book update(Long id, Book book) throws Exception {
            String book_json = objectMapper.writeValueAsString(book);

            HttpClient client = HttpClient.newHttpClient();
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(URL_BASE + "/" + id))
                    .header("Content-Type", "application/json")
                    .PUT(HttpRequest.BodyPublishers.ofString(book_json)).build();

            HttpResponse<String> response = client.send(request,
                    HttpResponse.BodyHandlers.ofString());

            Book book_obj = objectMapper.readValue(response.body(), Book.class);


            return book_obj;
    }

    public void delete(Long id) throws Exception {
            HttpClient client = HttpClient.newHttpClient();
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(URL_BASE + "/" + id))
                    .DELETE().build();

            HttpResponse<String> response = client.send(request,
                    HttpResponse.BodyHandlers.ofString());

    }
}
