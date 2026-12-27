public class Main {
    public static void main(String[] args) {
        PhoneShop astana = new PhoneShop(3);
        PhoneShop atyrau = new PhoneShop(2);

        Smartphone iphone = new Smartphone("iPhone 18 Pro", 650000);
        Smartphone samsung = new Smartphone("Samsung S24", 300000);
        Smartphone xiaomi = new Smartphone("Xiaomi 15");

        System.out.println("AITU Legend, Astana");
        astana.printAll();
        astana.add(iphone);
        astana.add(samsung);
        astana.add(xiaomi);
        astana.printAll();
        System.out.println("Add to full shop: " + astana.add(new Smartphone("Pixel 10")));

        System.out.println("GUW Mobile, Atyrau");
        atyrau.add(new Smartphone("iPhone 17", 500000));
        atyrau.add(new Smartphone("Nokia 3310", 15000));
        atyrau.printAll();
        System.out.println("Average price: " + atyrau.averagePrice());

        System.out.println("Sale");
        System.out.println("Sold: " + samsung.sell());
        System.out.println("Sold again: " + samsung.sell());
        System.out.println("In stock: " + astana.countAvailable() + " of " + astana.getCount());
        samsung.restock();
        System.out.println("After restock: " + samsung.isAvailable());

        System.out.println("Changes");
        iphone.applyDiscount(15);
        xiaomi.setModel("Xiaomi 15 Pro");
        xiaomi.setPrice(250000);
        System.out.println(xiaomi.getId() + " " + xiaomi.getModel() + " " + xiaomi.getPrice());
        System.out.println("Found: " + astana.findById(iphone.getId()));
        System.out.println("Removed: " + astana.removeById(samsung.getId()));
        astana.printAll();
        System.out.println("Average price: " + astana.averagePrice());

        try {
            iphone.setPrice(-500);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}