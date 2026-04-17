package com.pluralsight;

import com.pluralsight.model.Book;
import com.pluralsight.ui.Console;

import java.util.Arrays;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static Scanner scanner = new Scanner(System.in);
    static void main() {
        Book[] books = new Book[20];

        int numberOfbBooks;

        books[0] = new Book(101, "9780439708180", "Harry Potter and the Sorcerer's Stone", false, "");
        books[1] = new Book(102, "9780439064873", "Harry Potter and the Chamber of Secrets", true, "Andy");
        books[2] = new Book(103, "9780618640157", "The Lord of the Rings: The Fellowship of the Ring", false, "");
        books[3] = new Book(104, "9780618640188", "The Lord of the Rings: The Two Towers", false, "");
        books[4] = new Book(105, "9780618640195", "The Lord of the Rings: The Return of the King", true, "Sarah");
        books[5] = new Book(106, "9780307474278", "The Da Vinci Code", false, "");
        books[6] = new Book(107, "9781451673319", "Fahrenheit 451", false, "");
        books[7] = new Book(108, "9780061120084", "To Kill a Mockingbird", true, "Michael");
        books[8] = new Book(109, "9780743273565", "The Great Gatsby", false, "");
        books[9] = new Book(110, "9780316769488", "The Catcher in the Rye", false, "");
        books[10] = new Book(111, "9780141439600", "Pride and Prejudice", true, "Emma");
        books[11] = new Book(112, "9780385472579", "Zen and the Art of Motorcycle Maintenance", false, "");
        books[12] = new Book(113, "9780553386790", "A Game of Thrones", true, "Chris");
        books[13] = new Book(114, "9780060850524", "Brave New World", false, "");
        books[14] = new Book(115, "9780140283334", "1984", true, "Alex");
        books[15] = new Book(116, "9780307387899", "The Road", false, "");
        books[16] = new Book(117, "9780374533557", "Sapiens: A Brief History of Humankind", false, "");
        books[17] = new Book(118, "9780596009205", "Head First Java", true, "Taylor");
        books[18] = new Book(119, "9780134685991", "Effective Java", false, "");
        books[19] = new Book(120, "9781491950357", "Clean Code", true, "Jordan");

        numberOfbBooks = 20;

        String homeScreenPrompt = """
                ==== Library Selfcheckout ====
                What would you like to do today?
                1. Show Available Books
                2. Show Checkout Books
                3. Exit 

                """;


        int userInput;
        do {
            userInput = Console.askForInt(homeScreenPrompt);

            switch (userInput) {
                case 1:
                    listAvailableBooks(books);
                    break;
                case 2:
                    listCheckedoutBooks(books);
            }
        } while (userInput != 3);
        System.out.printf("Thank you! Have a nice day.");
    }

    public static int userHomeScreenOption() {
        boolean isValidInput = false;
        int input = 0;


        while (!isValidInput){
            try{

                input = scanner.nextInt();
                System.out.printf("Input" + input);
                isValidInput = true;
            } catch (InputMismatchException e) {
                System.out.printf("Mismatch Input Error. Please try again.");
                scanner.nextLine();
            }
        }
        return  input;




    }

    public static String userSelectedCheckoutKioskOption() {
        String checkoutKioskPrompt = """
                Neighborhood Library Checkout
                C - Check In a book
                X - Go back to the home screen
           
                """;
        boolean isValidInput = false;
        String input = "";
        while(!isValidInput) {
            try {
                System.out.printf(checkoutKioskPrompt);
                input = scanner.nextLine();
                scanner.nextLine();
                isValidInput = true;
            } catch (InputMismatchException e) {
                System.out.printf("Mismatch Input Error. Please try again.");
                scanner.nextLine();
            }
        }
        return  input;
    }

    public static void listAvailableBooks(Book[] books){
    System.out.printf("Available Books:");
      for (Book book : books) {
          if (book.isCheckedOut() == false) {

              System.out.printf("\n ID: %d ISBN: %s Title: %s", book.getId(), book.getIsbn(), book.getTitle());
          }
          }
      }
    public static void listCheckedoutBooks(Book[] books){
    System.out.println("Books currently checked out: ");
      for (Book book : books) {
          if (book.isCheckedOut() == true) {
              System.out.println(book);
          }






          }
      }




    public static void displayBooks(Book[] books){
        for(int i = 0; i < books.length ; i++){
            Book b = books[i];
            System.out.println(b.toString());
        }
    }
}


