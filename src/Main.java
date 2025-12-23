public class Main {
    public static void main(String[] args) {

        Furniture f = new Furniture("Ikea", 199.99, "Дерево");
        Wardrobe w = new Wardrobe("ShkafPro", 350.5, "Металл", 120, 60, 200);
        Table t = new Table("WoodLine", 250.0, "Дерево", 3, 1.5);
        Chair c = new Chair("SitWell", 120.0, "Пластик", true);

        WriterInfo.write(f);
        WriterInfo.write(w);
        WriterInfo.write(t);
        WriterInfo.write(c);
    }
}

