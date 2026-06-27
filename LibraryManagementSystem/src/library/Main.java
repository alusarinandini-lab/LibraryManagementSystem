package library;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Library lib = new Library();

        while (true) {

            System.out.println("\n===== LIBRARY MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Book");
            System.out.println("2. View Books");
            System.out.println("3. Issue Book");
            System.out.println("4. Return Book");
            System.out.println("5. Search Book");
            System.out.println("6. Delete Book");
            System.out.println("7. Count Books");
            System.out.println("8. Exit");

            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:

                    System.out.print("Enter Book ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Book Title: ");
                    String title = sc.nextLine();

                    System.out.print("Enter Author Name: ");
                    String author = sc.nextLine();

                    Book book = new Book(id, title, author);
                    lib.addBook(book);
                    break;

                case 2:

                    lib.viewBooks();
                    break;

                case 3:

                    System.out.print("Enter Book ID to Issue: ");
                    int issueId = sc.nextInt();

                    lib.issueBook(issueId);
                    break;

                case 4:

                    System.out.print("Enter Book ID to Return: ");
                    int returnId = sc.nextInt();

                    lib.returnBook(returnId);
                    break;

                case 5:

                    System.out.print("Enter Book ID to Search: ");
                    int searchId = sc.nextInt();

                    lib.searchBook(searchId);
                    break;

                case 6:

                    System.out.print("Enter Book ID to Delete: ");
                    int deleteId = sc.nextInt();

                    lib.deleteBook(deleteId);
                    break;

                case 7:

                    lib.countBooks();
                    break;

                case 8:

                    System.out.println("Thank you for using Library Management System.");
                    sc.close();
                    System.exit(0);

                default:

                    System.out.println("Invalid Choice.");
            }
        }
    }
}