//Nimi: Aida Liukkonen
//Päivämäärä: 16.2.2026
//Tehtävä: Viikko6

package main;

public class Drum extends Instrument {
    public Drum(String manufacturer, int price) {
        super(manufacturer, price);
    }

    public void playBeat() {
        System.out.println(getManufacturer() + " rummut soittavat komppia!");
    }
}


