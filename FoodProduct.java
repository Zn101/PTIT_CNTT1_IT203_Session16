public class FoodProduct extends Product {
    private int discountPercent;
    public FoodProduct(String id, String name, int price, int discountPercent) {
        super(id, name, price);
        this.discountPercent = discountPercent;
    }

    public double calculateFinalPrice() {
        int price = this.getPrice();
        return (price - ((double) (price * discountPercent) / 100));
    }
    @Override
    public void displayInfo(){
        System.out.println(this.getId());
        System.out.println(this.getName());
        System.out.println(calculateFinalPrice());
        System.out.println(discountPercent/100);
    }
}