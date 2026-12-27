public class SmartphoneTest {
    public static void main(String[] args) {
        Smartphone phone = new Smartphone("iPhone", 1000);
        check("price is saved", phone.getPrice() == 1000);
        check("sell works", phone.sell());
        check("price 1 is accepted", new Smartphone("Nokia", 1).getPrice() == 1);

        phone.applyDiscount(90);
        check("maximum discount 90 works", phone.getPrice() == 100);

        PhoneShop shop = new PhoneShop(1);
        check("empty shop average is 0", shop.averagePrice() == 0);
        check("add works", shop.add(phone));
        check("full shop rejects phone", !shop.add(new Smartphone("Pixel")));
        check("remove unknown ID returns false", !shop.removeById(999));

        try {
            new Smartphone("iPhone", 0);
            check("price 0 is rejected", false);
        } catch (IllegalArgumentException e) {
            check("price 0 is rejected", true);
        }

        try {
            new Smartphone("", 1000);
            check("empty model is rejected", false);
        } catch (IllegalArgumentException e) {
            check("empty model is rejected", true);
        }
    }

    static void check(String name, boolean ok) {
        System.out.println((ok ? "PASS: " : "FAIL: ") + name);
    }
}