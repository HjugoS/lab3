public class Table extends Furniture {
    private int drawers;
    private double surfaceArea;

    public Table() {
        super();
        this.drawers = 0;
        this.surfaceArea = 0;
    }

    public Table(String manufacturer, double price, int drawers) {
        super(manufacturer, price);
        this.drawers = drawers;
        this.surfaceArea = 0;
    }

    public Table(String manufacturer, double price, String material, int drawers, double surfaceArea) {
        super(manufacturer, price, material);
        this.drawers = drawers;
        this.surfaceArea = surfaceArea;
    }

    @Override
    public String producerInfo() {
        return "Стол от производителя: " + manufacturer;
    }
}
