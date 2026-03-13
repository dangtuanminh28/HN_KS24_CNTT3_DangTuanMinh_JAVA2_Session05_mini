public abstract class MenuItem {
    private String id;
    private String name;
    private double basePrice;

    public MenuItem(String id, String name, double basePrice) {
        this.id = id;
        this.name = name;
        this.basePrice = basePrice;
    }

    public abstract double calculatePrice();

    public String getId() { return id; }
    public String getName() { return name; }
    public double getBasePrice() { return basePrice; }
}

class Drink extends MenuItem {
    private String size; // S, M, L

    public Drink(String id, String name, double basePrice, String size) {
        super(id, name, basePrice);
        this.size = size;
    }

    @Override
    public double calculatePrice() {
        if (size.equalsIgnoreCase("L")) {
            return getBasePrice() + 15.0;
        }
        else if (size.equalsIgnoreCase("M")) {
            return getBasePrice() + 10.0;
        } else {
            return getBasePrice();
        }
    }
}