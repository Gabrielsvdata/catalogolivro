
import model.Book;
import service.BookService;
import service.GutendexService;

import java.util.List;
import java.util.Scanner;

public class Main {
    private static BookService bookService = new BookService();
    private static GutendexService gutendexService = new GutendexService();

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int choice;

        do {
            System.out.println("Welcome to the Book Catalog!");
            System.out.println("1 - Search book by title");
            System.out.println("2 - List registered books");
            System.out.println("3 - List registered authors");
            System.out.println("4 - List authors alive in a given year");
            System.out.println("5 - List books by language");
            System.out.println("0 - Exit");
            System.out.print("Enter your choice: ");
            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter book title: ");
                    String title = scanner.nextLine();
                    bookService.searchBooks(title);
                    break;
                case 2:
                    bookService.listAllBooks();
                    break;
                case 3:
                    bookService.listAllAuthors();
                    break;
                case 4:
                    System.out.print("Enter year: ");
                    int year = scanner.nextInt();
                    bookService.listAuthorsAliveInYear(year);
                    break;
                case 5:
                    System.out.println("Es - spanish");
                    System.out.println("En - english");
                    System.out.println("Fr - french");
                    System.out.println("Pt - portuguese");
                    System.out.print("Enter language: ");
                    String language = scanner.nextLine();
                    bookService.listBooksByLanguage(language);
                    break;
                case 0:
                    System.out.println("Exiting...");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        } while (choice != 0);
    }
}
