
package service;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import model.Author;
import model.Book;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.ArrayList;
import java.util.List;

public class GutendexService {
    private static final String API_URL = "https://gutendex.com/books/";

    public List<Book> searchBooks(String query) {
        List<Book> books = new ArrayList<>();
        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(API_URL + "?search=" + query.replace(" ", "%20")))
                .build();

        try {
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
            ObjectMapper mapper = new ObjectMapper();
            JsonNode root = mapper.readTree(response.body());
            JsonNode results = root.path("results");

            if (results.isArray()) {
                for (JsonNode node : results) {
                    Book book = new Book();
                    book.setTitle(node.path("title").asText());
                    book.setDownloadCount(node.path("download_count").asInt());
                    if (node.path("languages").isArray() && node.path("languages").size() > 0) {
                        book.setLanguage(node.path("languages").get(0).asText());
                    }

                    JsonNode authorsNode = node.path("authors");
                    if (authorsNode.isArray() && authorsNode.size() > 0) {
                        JsonNode authorNode = authorsNode.get(0);
                        Author author = new Author();
                        author.setName(authorNode.path("name").asText());
                        author.setBirthYear(authorNode.path("birth_year").asInt());
                        author.setDeathYear(authorNode.path("death_year").asInt());
                        book.setAuthor(author);
                    }
                    books.add(book);
                }
            }
        } catch (IOException | InterruptedException e) {
            e.printStackTrace();
        }
        return books;
    }
}
