public class WriterInfo {

    public static void write(Furniture f) {
        System.out.println("----- Информация -----");
        System.out.println("Производитель: " + f.getManufacturer());
        System.out.println("Цена: " + f.getPrice());
        System.out.println("Материал: " + f.getMaterial());
        System.out.println(f.producerInfo());
        System.out.println();
    }
}

