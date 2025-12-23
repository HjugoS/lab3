public class Furniture {
    protected String manufacturer;
    protected double price;
    protected String material;

    public Furniture() {
        this.manufacturer = "Unknown";
        this.price = 0;
        this.material = "Unknown";
    }

    public Furniture(String manufacturer, double price) {
        this.manufacturer = manufacturer;
        this.price = price;
        this.material = "Unknown";
    }

    public Furniture(String manufacturer, double price, String material) {
        this.manufacturer = manufacturer;
        this.price = price;
        this.material = material;
    }

    public String getManufacturer() {
        return manufacturer;
    }

    public double getPrice() {
        return price;
    }

    public String getMaterial() {
        return material;
    }

    public String producerInfo() {
        return "Производитель: " + manufacturer;
    }
}
