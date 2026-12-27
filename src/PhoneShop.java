public class PhoneShop {
    private Smartphone[] phones;
    private int count;

    public PhoneShop(int size) {
        if (size <= 0) {
            throw new IllegalArgumentException("Size must be positive");
        }
        phones = new Smartphone[size];
    }

    public boolean add(Smartphone phone) {
        if (phone == null || count == phones.length) return false;
        phones[count] = phone;
        count++;
        return true;
    }

    public boolean removeById(int id) {
        for (int i = 0; i < count; i++) {
            if (phones[i].getId() == id) {
                phones[i] = phones[count - 1];
                phones[count - 1] = null;
                count--;
                return true;
            }
        }
        return false;
    }

    public Smartphone findById(int id) {
        for (int i = 0; i < count; i++) {
            if (phones[i].getId() == id) return phones[i];
        }
        return null;
    }

    public double averagePrice() {
        if (count == 0) return 0;
        double sum = 0;
        for (int i = 0; i < count; i++) {
            sum += phones[i].getPrice();
        }
        return sum / count;
    }

    public int countAvailable() {
        int result = 0;
        for (int i = 0; i < count; i++) {
            if (phones[i].isAvailable()) result++;
        }
        return result;
    }

    public int getCount() {
        return count;
    }

    public void printAll() {
        if (count == 0) {
            System.out.println("Shop is empty");
            return;
        }
        for (int i = 0; i < count; i++) {
            System.out.println(phones[i]);
        }
    }
}