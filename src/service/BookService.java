
package service;

import model.Book;
import model.Author;
import repository.BookRepository;
import repository.AuthorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class BookService {
    @Autowired
    private BookRepository bookRepository;

    @Autowired
    private AuthorRepository authorRepository;

    @Autowired
    private GutendexService gutendexService;

    public void searchBooks(String title) {
        List<Book> books = gutendexService.searchBooks(title);
        for (Book book : books) {
            System.out.println("----- LIVRO -----");
            System.out.println("Title: " + book.getTitle());
            if (book.getAuthor() != null) {
                System.out.println("Author: " + book.getAuthor().getName());
            }
            System.out.println("Language: " + book.getLanguage());
            System.out.println("Download count: " + book.getDownloadCount());
            System.out.println("-----------------");

            if (book.getAuthor() != null) {
                Author existingAuthor = authorRepository.findByName(book.getAuthor().getName());
                if (existingAuthor != null) {
                    book.setAuthor(existingAuthor);
                } else {
                    authorRepository.save(book.getAuthor());
                }
            }

            List<Book> existingBooks = bookRepository.findByTitleContainingIgnoreCase(book.getTitle());
            if (existingBooks.isEmpty()) {
                 bookRepository.save(book);
            }
        }
    }

    public void listAllBooks() {
        List<Book> books = bookRepository.findAll();
        for (Book book : books) {
            System.out.println("----- LIVRO -----");
            System.out.println("Title: " + book.getTitle());
            if (book.getAuthor() != null) {
                System.out.println("Author: " + book.getAuthor().getName());
            }
            System.out.println("Language: " + book.getLanguage());
            System.out.println("Download count: " + book.getDownloadCount());
            System.out.println("-----------------");
        }
    }

    public void listAllAuthors() {
        List<Author> authors = authorRepository.findAll();
        for (Author author : authors) {
            System.out.println("Author: " + author.getName());
            System.out.println("Birth year: " + author.getBirthYear());
            System.out.println("Death year: " + author.getDeathYear());
            if (author.getBooks() != null && !author.getBooks().isEmpty()) {
                List<String> bookTitles = author.getBooks().stream().map(Book::getTitle).collect(Collectors.toList());
                System.out.println("Books: " + bookTitles);
            }
        }
    }

    public void listAuthorsAliveInYear(int year) {
        List<Author> authors = authorRepository.findByBirthYearLessThanEqualAndDeathYearGreaterThanEqual(year, year);
        for (Author author : authors) {
            System.out.println("Author: " + author.getName());
            System.out.println("Birth year: " + author.getBirthYear());
            System.out.println("Death year: " + author.getDeathYear());
            if (author.getBooks() != null && !author.getBooks().isEmpty()) {
                List<String> bookTitles = author.getBooks().stream().map(Book::getTitle).collect(Collectors.toList());
                System.out.println("Books: " + bookTitles);
            }
        }
    }

    public void listBooksByLanguage(String language) {
        List<Book> books = bookRepository.findByLanguage(language);
        for (Book book : books) {
            System.out.println("----- LIVRO -----");
            System.out.println("Title: " + book.getTitle());
            if (book.getAuthor() != null) {
                System.out.println("Author: " + book.getAuthor().getName());
            }
            System.out.println("Language: " + book.getLanguage());
            System.out.println("Download count: " + book.getDownloadCount());
            System.out.println("-----------------");
        }
    }
}
