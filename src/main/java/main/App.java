//Nimi: Aida Liukkonen
//Päivämäärä: 9.2.2026
//Tehtävä: V5T1

package main;

import java.util.ArrayList;
import java.util.Scanner;

public class App {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Anna tehtaalle nimi:");
        String factoryName = sc.nextLine();

        Factory factory = new Factory(factoryName);

        boolean exit = false;

        while (!exit) {
            System.out.println("1) Lisää kone");
            System.out.println("2) Listaa kaikki koneet");
            System.out.println("0) Lopeta ohjelma");

            String input = sc.nextLine();
            int i = Integer.parseInt(input);

            switch (i) {

                case 1:
                    System.out.println("Anna koneen tyyppi:");
                    String type = sc.nextLine();

                    System.out.println("Anna koneen malli:");
                    String model = sc.nextLine();

                    System.out.println("Anna työntekijän nimi:");
                    String workerName = sc.nextLine();

                    System.out.println("Anna työntekijän ammattinimike:");
                    String workerRole = sc.nextLine();

                    Worker worker = new Worker(workerName, workerRole);
                    Machine machine = new Machine(type, model, worker);

                    factory.addMachine(machine);

                    System.out.println("Kone lisätty!");
                    break;

                case 2:
                    System.out.println("Tehtaasta " + factory.getName() + " löytyy seuraavat koneet:");

                    ArrayList<Machine> machines = factory.getMachines();

                    for (Machine m : machines) {
                        System.out.println(m.getMachineDetails());
                        System.out.println();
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

