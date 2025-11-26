package Library_Management_System;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Library library = new Library();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n====== Library Menu ======");
            System.out.println("1. Add Book");
            System.out.println("2. View Books");
            System.out.println("3. Add User");
            System.out.println("4. View Users");
            System.out.println("5. Issue Book");
            System.out.println("6. Return Book");
            System.out.println("7. Search Book");
            System.out.println("8. Exit");
            System.out.print("Enter choice: ");

            String input = sc.nextLine();

            int choice;
            try {
                choice = Integer.parseInt(input);
            } catch (Exception e) {
                System.out.println("Invalid input. Enter numbers only.");
                continue;
            }

            switch (choice) {
                case 1:
                    System.out.print("Enter Title: ");
                    String t = sc.nextLine();
                    System.out.print("Enter Author: ");
                    String a = sc.nextLine();
                    library.addBook(t, a);
                    break;

                case 2:
                    library.viewBooks();
                    break;

                case 3:
                    System.out.print("Enter User Name: ");
                    String n = sc.nextLine();
                    library.addUser(n);
                    break;

                case 4:
                    library.viewUsers();
                    break;

                case 5:
                    System.out.print("Enter Book ID: ");
                    int bId = Integer.parseInt(sc.nextLine());
                    System.out.print("Enter User ID: ");
                    int uId = Integer.parseInt(sc.nextLine());
                    library.issueBook(bId, uId);
                    break;

                case 6:
                    System.out.print("Enter Book ID: ");
                    int rb = Integer.parseInt(sc.nextLine());
                    library.returnBook(rb);
                    break;

                case 7:
                    System.out.print("Enter Keyword: ");
                    String kw = sc.nextLine();
                    library.searchBook(kw);
                    break;

                case 8:
                    library.saveData();
                    System.out.println(" Thank you! Data saved.");
                    System.exit(0);
                    break;

                default:
                    System.out.println("Enter a number between 1-8.");
            }
        }
    }
}
