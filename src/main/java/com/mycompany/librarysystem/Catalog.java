package oodiproject;

import java.util.ArrayList;
import java.io.*;

public class Catalog {

    private ArrayList<Book> books;

    public Catalog() {
        books = new ArrayList<>();
    }

    public void addBook(Book book) {
        books.add(book);
    }

    public void searchByTitle(String title) {

        boolean found = false;

        for (Book book : books) {

            if (book.getTitle().equalsIgnoreCase(title)) {

                System.out.println(book.getDetails());
                found = true;
            }
        }

        if (!found) {
            System.out.println("Book not found.");
        }
    }

    public void searchByAuthor(String author) {

        boolean found = false;

        for (Book book : books) {

            if (book.getAuthor().equalsIgnoreCase(author)) {

                System.out.println(book.getDetails());
                found = true;
            }
        }

        if (!found) {
            System.out.println("Book not found.");
        }
    }

    public void filterByGenre(String genre) {

        boolean found = false;

        for (Book book : books) {

            if (book.getGenre().equalsIgnoreCase(genre)) {

                System.out.println(book.getDetails());
                found = true;
            }
        }

        if (!found) {
            System.out.println("Book not found.");
        }
    }

    // NEW METHODS

    public void displayAllBooks() {

        for (Book book : books) {
            System.out.println(book.getDetails());
            System.out.println("------------------");
        }
    }

    public void deleteBook(int bookID) {

        for (Book book : books) {

            if (book.getBookID() == bookID) {

                books.remove(book);
                System.out.println("Book deleted.");
                return;
            }
        }

        System.out.println("Book not found.");
    }

    public ArrayList<Book> getBooks() {
        return books;
    }

    // FILE STORAGE

    public void saveBooksToFile() {

        try {

            FileWriter writer = new FileWriter("books.txt");

            for (Book book : books) {

                writer.write(book.getDetails());
                writer.write("\n====================\n");
            }

            writer.close();

            System.out.println("Books saved successfully.");

        } catch (IOException e) {

            System.out.println("Error saving file.");
        }
    }
}