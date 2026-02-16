//Nimi: Aida Liukkonen
//Päivämäärä: 16.2.2026
//Tehtävä: Viikko6

package main;

import java.util.ArrayList;
import java.util.Scanner;

public class App {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArrayList<Instrument> instruments = new ArrayList<>();

        boolean exit = false;

        while (!exit) {
            System.out.println("1) Lisää soitin");
            System.out.println("2) Listaa soittimet");
            System.out.println("3) Viritä kielisoittimet");
            System.out.println("4) Soita rumpuja");
            System.out.println("0) Lopeta ohjelma");

            String input = sc.nextLine();
            int choice = Integer.parseInt(input);

            switch (choice) {

                case 1:
                    System.out.println("Minkä soittimen haluat lisätä? 1) Kitara, 2) Viulu, 3) Rummut");
                    int type = Integer.parseInt(sc.nextLine());

                    if (type < 1 || type > 3) {
                        System.out.println("Virheellinen soitinvalinta.");
                        break;
                    }

                    System.out.println("Anna valmistajan nimi:");
                    String manufacturer = sc.nextLine();

                    System.out.println("Anna hinta euroina:");
                    int price = Integer.parseInt(sc.nextLine());

                    if (type == 1) {
                        instruments.add(new Guitar(manufacturer, price));
                    } else if (type == 2) {
                        instruments.add(new Violin(manufacturer, price));
                    } else {
                        instruments.add(new Drum(manufacturer, price));
                    }

                    System.out.println("Soitin lisätty listaan!");
                    break;

                case 2:
                    if (instruments.isEmpty()) {
                        System.out.println("Ei lisättyjä soittimia.");
                    } else {
                        for (Instrument inst : instruments) {
                            System.out.println(inst.getDetails());
                        }
                    }
                    break;

                case 3:
                    for (Instrument inst : instruments) {
                        if (inst instanceof StringInstrument) {
                            ((StringInstrument) inst).tune();
                        }
                    }
                    break;

                case 4:
                    for (Instrument inst : instruments) {
                        if (inst instanceof Drum) {
                            ((Drum) inst).playBeat();
                        }
                    }
                    break;
                case 0:
                    System.out.println("Kiitos ohjelman käytöstä.");
                    exit = true;
                    break;

                default:
                    System.out.println("Syöte oli väärä");
                    break;
            }
        }

        sc.close();
    }
}

