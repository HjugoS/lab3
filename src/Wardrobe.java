public class Wardrobe extends Furniture {
    private double width;
    private double depth;
    private double height;

    public Wardrobe() {
        super();
        this.width = 0;
        this.depth = 0;
        this.height = 0;
    }

    public Wardrobe(String manufacturer, double price, double width) {
        super(manufacturer, price);
        this.width = width;
        this.depth = 0;
        this.height = 0;
    }

    public Wardrobe(String manufacturer, double price, String material, double width, double depth, double height) {
        super(manufacturer, price, material);
        this.width = width;
        this.depth = depth;
        this.height = height;
    }

    @Override
    public String producerInfo() {
        return "Шкаф от фирмы: " + manufacturer;
    }
}
