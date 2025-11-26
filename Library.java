package Library_Management_System;

import java.io.*;
import java.util.*;

public class Library {

    private List<Book> books;
    private List<User> users;
    private Map<Integer, Integer> issuedBooks;

    private static int bookIdCounter = 1;
    private static int userIdCounter = 1;

    public Library() {
        books = load("books.dat", new ArrayList<>());
        users = load("users.dat", new ArrayList<>());
        issuedBooks = load("issued.dat", new HashMap<>());

        if (!books.isEmpty()) {
            bookIdCounter = books.get(books.size() - 1).getId() + 1;
        }
        if (!users.isEmpty()) {
            userIdCounter = users.get(users.size() - 1).getId() + 1;
        }
    }

    
    public void addBook(String title, String author) {
        Book book = new Book();
        book.setId(bookIdCounter++);
        book.setTitle(title);
        book.setAuthor(author);
        book.setIssued(false);

        books.add(book);
        System.out.println(" Book Added: " + book);
    }

    public void viewBooks() {
        if (books.isEmpty()) {
            System.out.println("No Books Available.");
        } else {
            books.forEach(System.out::println);
        }
    }

    public void searchBook(String keyword) {
        boolean found = false;

        for (Book b : books) {
            if (b.getTitle().toLowerCase().contains(keyword.toLowerCase()) ||
                b.getAuthor().toLowerCase().contains(keyword.toLowerCase())) {
                System.out.println(b);
                found = true;
            }
        }

        if (!found) {
            System.out.println("No matching book found.");
        }
    }

    
    public void addUser(String name) {
        User user = new User();
        user.setId(userIdCounter++);
        user.setName(name);

        users.add(user);
        System.out.println(" User Added: " + user);
    }

    public void viewUsers() {
        if (users.isEmpty()) {
            System.out.println("No Users Available.");
        } else {
            users.forEach(System.out::println);
        }
    }

    
    public void issueBook(int bookId, int userId) {
        Book book = findBook(bookId);
        User user = findUser(userId);

        if (book == null) {
            System.out.println(" Book Not Found.");
            return;
        }
        if (user == null) {
            System.out.println(" User Not Found.");
            return;
        }
        if (book.isIssued()) {
            System.out.println(" Book Already Issued.");
            return;
        }

        book.setIssued(true);
        issuedBooks.put(bookId, userId);
        System.out.println(" Book Issued Successfully.");
    }

    public void returnBook(int bookId) {
        Book book = findBook(bookId);

        if (book == null || !book.isIssued()) {
            System.out.println(" Book is not issued.");
            return;
        }

        book.setIssued(false);
        issuedBooks.remove(bookId);
        System.out.println(" Book Returned Successfully.");
    }

    
    private Book findBook(int id) {
        return books.stream().filter(b -> b.getId() == id).findFirst().orElse(null);
    }

    private User findUser(int id) {
        return users.stream().filter(u -> u.getId() == id).findFirst().orElse(null);
    }

    
    public void saveData() {
        save(books, "books.dat");
        save(users, "users.dat");
        save(issuedBooks, "issued.dat");
    }

    private void save(Object obj, String file) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(file))) {
            oos.writeObject(obj);
        } catch (Exception e) {
            System.out.println("Error saving: " + file);
        }
    }

    @SuppressWarnings("unchecked")
    private <T> T load(String file, T defaultValue) {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
            return (T) ois.readObject();
        } catch (Exception e) {
            return defaultValue;
        }
    }
}
