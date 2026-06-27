package library;

import java.util.ArrayList;

public class Library {

    ArrayList<Book> books = new ArrayList<>();

    // Add Book
    public void addBook(Book b) {

        for (Book book : books) {

            if (book.id == b.id) {
                System.out.println("Book ID already exists.");
                return;
            }
        }

        books.add(b);
        System.out.println("Book added successfully.");
    }

    // View Books
    public void viewBooks() {

        if (books.isEmpty()) {
            System.out.println("No books available.");
            return;
        }

        System.out.println("\n========== BOOK LIST ==========");

        for (Book b : books) {

            System.out.println("ID      : " + b.id);
            System.out.println("Title   : " + b.title);
            System.out.println("Author  : " + b.author);
            System.out.println("Status  : " + (b.isIssued ? "Issued" : "Available"));
            System.out.println("------------------------------");
        }
    }

    // Issue Book
    public void issueBook(int id) {

        for (Book b : books) {

            if (b.id == id) {

                if (b.isIssued) {
                    System.out.println("Book already issued.");
                } else {
                    b.isIssued = true;
                    System.out.println("Book issued successfully.");
                }

                return;
            }
        }

        System.out.println("Book not found.");
    }

    // Return Book
    public void returnBook(int id) {

        for (Book b : books) {

            if (b.id == id) {

                if (!b.isIssued) {
                    System.out.println("Book is already available.");
                } else {
                    b.isIssued = false;
                    System.out.println("Book returned successfully.");
                }

                return;
            }
        }

        System.out.println("Book not found.");
    }

    // Search Book
    public void searchBook(int id) {

        for (Book b : books) {

            if (b.id == id) {

                System.out.println("\n===== BOOK FOUND =====");
                System.out.println("ID      : " + b.id);
                System.out.println("Title   : " + b.title);
                System.out.println("Author  : " + b.author);
                System.out.println("Status  : " + (b.isIssued ? "Issued" : "Available"));

                return;
            }
        }

        System.out.println("Book not found.");
    }

    // Delete Book
    public void deleteBook(int id) {

        for (int i = 0; i < books.size(); i++) {

            Book b = books.get(i);

            if (b.id == id) {

                if (b.isIssued) {
                    System.out.println("Cannot delete. Book is currently issued.");
                } else {
                    books.remove(i);
                    System.out.println("Book deleted successfully.");
                }

                return;
            }
        }

        System.out.println("Book not found.");
    }

    // Count Books
    public void countBooks() {

        int total = books.size();
        int issued = 0;
        int available = 0;

        for (Book b : books) {

            if (b.isIssued) {
                issued++;
            } else {
                available++;
            }
        }

        System.out.println("\n===== LIBRARY STATISTICS =====");
        System.out.println("Total Books      : " + total);
        System.out.println("Available Books  : " + available);
        System.out.println("Issued Books     : " + issued);
    }
}