//Nimi: Aida Liukkonen
//Päivämäärä: 16.2.2026
//Tehtävä: Viikko6

package main;

public class Instrument {
    private String manufacturer;
    private int price;

    public Instrument(String manufacturer, int price) {
        this.manufacturer = manufacturer;
        this.price = price;
    }

    public String getDetails() {
        return "Valmistaja: " + manufacturer + ", Hinta: " + price + "e";
    }

    public String getManufacturer() {
        return manufacturer;
    }
}

