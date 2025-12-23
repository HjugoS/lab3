public class Chair extends Furniture {
    private boolean adjustableBack;

    public Chair() {
        super();
        this.adjustableBack = false;
    }

    public Chair(String manufacturer, double price, boolean adjustableBack) {
        super(manufacturer, price);
        this.adjustableBack = adjustableBack;
    }

    public Chair(String manufacturer, double price, String material, boolean adjustableBack) {
        super(manufacturer, price, material);
        this.adjustableBack = adjustableBack;
    }

    @Override
    public String producerInfo() {
        return "Стул фирмы: " + manufacturer;
    }
}
