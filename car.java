class car {
    String brand;
    double price;

    static String company = "ABC Motors";

    car(String brand, double price) {
        this.brand = brand;
        this.price = price;
    }

    void display() {
        System.out.println("Company: " + company);
        System.out.println("Brand: " + brand);
        System.out.println("Price: " + price);
        System.out.println();
    }

    public static void main(String[] args) {
        car c1 = new car("Toyota", 800000);
        car c2 = new car("Honda", 900000);
        car c3 = new car("Hyundai", 700000);

        c1.display();
        c2.display();
        c3.display();
    }
}