public abstract class Product {

    private String id;
    private String name;
    private int price;

    public Product(String id, String name, int price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }

    public String getId() {
        return id;
    }
    public String getName() { return name; }
    public int getPrice() { return price; }

    public abstract double calculateFinalPrice();

    public void displayInfo() {
        System.out.println(id);
        System.out.println(name);
        System.out.println(price);
    }
}