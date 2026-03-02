//Nimi: Aida Liukkonen
//Päivämäärä: 2.3.2026
//Tehtävä: Viikko7

package main.Viikko7;

import java.util.ArrayList;

public class Library {
    private ArrayList<Book> books = new ArrayList<>();

    public void addBook(Book b) {
        books.add(b);
    }

    public ArrayList<Book> getBooks() {
        return books;
    }

    public void listBooks() {
        for (Book b : books) {
            b.displayInfo();
            System.out.println("Kirjan kategoria: " + b.categorize());
        }
        System.out.println("Kirjojen määrä kirjastossa on: " + totalCopies());
    }
        private int totalCopies() {
        int sum = 0;
        for (Book b : books) {
            sum += b.getCopies();
        }
        return sum;
    }

    public Book findBookByTitle(String title) {
        for (Book b : books) {
            if (b.getTitle().equalsIgnoreCase(title)) {
                return b;
            }
        }
        return null;
    }

}
