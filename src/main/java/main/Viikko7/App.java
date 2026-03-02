//Nimi: Aida Liukkonen
//Päivämäärä: 2.3.2026
//Tehtävä: Viikko7

package main.Viikko7;

import java.util.Scanner;

public class App {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Library library = new Library();

        boolean exit = false;

        while (!exit) {

            System.out.println("1) Lisää kirja");
            System.out.println("2) Listaa kirjat");
            System.out.println("3) Lainaa fiktiokirja");
            System.out.println("4) Palauta fiktiokirja");
            System.out.println("0) Lopeta ohjelma");

            String input = sc.nextLine();
            int i = Integer.parseInt(input);

            switch (i) {

                case 1:
                    System.out.println("Minkä kirjan haluat lisätä kirjastoon? 1) Fiktiokirja, 2) Tietokirja");
                    int type = Integer.parseInt(sc.nextLine());

                    System.out.println("Anna kirjan nimi:");
                    String title = sc.nextLine();

                    System.out.println("Anna kirjailijan nimi:");
                    String author = sc.nextLine();

                    System.out.println("Anna sivumäärä:");
                    int pages = Integer.parseInt(sc.nextLine());

                    System.out.println("Anna kirjojen määrä:");
                    int copies = Integer.parseInt(sc.nextLine());

                    if (type == 1) {
                        library.addBook(new FictionBook(title, author, pages, copies));
                        System.out.println("Kirja lisätty kirjastoon!");
                    } else if (type == 2) {
                        library.addBook(new NonFictionBook(title, author, pages, copies));
                        System.out.println("Kirja lisätty kirjastoon!");
                    } else {
                        System.out.println("Virheellinen kirjatyyppi.");
                    }
                    break;

                case 2:
                    library.listBooks();
                    break;

                case 3:
                    System.out.println("Anna lainattavan kirjan nimi:");
                    String borrowTitle = sc.nextLine();

                    Book borrowBook = library.findBookByTitle(borrowTitle);

                    if (borrowBook != null && borrowBook instanceof Borrowable) {
                        ((Borrowable) borrowBook).borrow();
                    } else {
                        System.out.println("Kirjaa ei löytynyt tai sitä ei voi lainata.");
                    }
                    break;
                
                case 4:
                    System.out.println("Anna palautettavan kirjan nimi:");
                    String returnTitle = sc.nextLine();

                    Book returnBook = library.findBookByTitle(returnTitle);

                    if (returnBook != null && returnBook instanceof Borrowable) {
                        ((Borrowable) returnBook).returnBook();
                    } else {
                        System.out.println("Kirjaa ei löytynyt tai sitä ei voi palauttaa.");
                    }
                    break;

                case 0:
                    System.out.println("Kiitos ohjelman käytöstä.");
                    exit = true;
                    break;

                default:
                    System.out.println("Virheellinen valinta.");
                    break;
            }
        }

        sc.close();
    }
}