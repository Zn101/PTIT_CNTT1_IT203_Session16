public class ElectronicProduct extends Product {
    private int warrantyMonths;
    public ElectronicProduct(String id, String name, int price, int warrantyMonths) {
        super(id, name, price);
        this.warrantyMonths = warrantyMonths;
    }

    public double calculateFinalPrice() {
        int price = this.getPrice();
        if (warrantyMonths > 12) {
            return (price + 1000000);
        } else {
            return price;
        }
    }
    @Override
    public void displayInfo(){
        System.out.println(this.getId());
        System.out.println(this.getName());
        System.out.println(calculateFinalPrice());
        System.out.println(warrantyMonths);
    }
}