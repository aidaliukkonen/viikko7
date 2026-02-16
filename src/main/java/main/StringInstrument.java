//Nimi: Aida Liukkonen
//Päivämäärä: 16.2.2026
//Tehtävä: Viikko6

package main;

public class StringInstrument extends Instrument {
    private int numberOfStrings;

    public StringInstrument(String manufacturer, int price, int numberOfStrings) {
        super(manufacturer, price);
        this.numberOfStrings = numberOfStrings;
    }

    public void tune() {
        System.out.println(getManufacturer() + " soittimesta viritettiin " + numberOfStrings + " kieltä!");
    }
}
