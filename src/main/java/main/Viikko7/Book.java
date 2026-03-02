//Nimi: Aida Liukkonen
//Päivämäärä: 2.3.2026
//Tehtävä: Viikko7

package main.Viikko7;

public abstract class Book {
    protected String title;
    protected String author;
    protected int pages;
    protected int copies;

    public Book(String title, String author, int pages, int copies) {
        this.title = title;
        this.author = author;
        this.pages = pages;
        this.copies = copies;
    }

    public abstract String categorize();

    public void displayInfo() {
        System.out.println("Nimi: " + title + ", Kirjailija: " + author +
                ", Sivut: " + pages + ", Määrä: " + copies);
    }

    public String getTitle() {
        return title;
    }

    public int getCopies() {
        return copies;
    }

    public void increaseCopies() {
        copies++;
    }

    public void decreaseCopies() {
        copies--;
    }
}
