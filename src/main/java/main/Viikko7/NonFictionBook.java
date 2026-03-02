//Nimi: Aida Liukkonen
//Päivämäärä: 2.3.2026
//Tehtävä: Viikko7

package main.Viikko7;

public class NonFictionBook extends Book {
    public NonFictionBook(String title, String author, int pages, int copies) {
        super(title, author, pages, copies);
    }

    @Override
    public String categorize() {
        return "Tietokirja";
    }

}
