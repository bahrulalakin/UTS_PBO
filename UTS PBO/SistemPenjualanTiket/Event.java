public class Event {
    private String name;
    private double price;
    private int stock;

    public Event(String name, double price, int stock) {
        this.name = name;
        this.price = price;
        this.stock = stock;
    }

    public String getName() { 
        return name; 
    }
    public double getPrice() { 
        return price; 
    }
    public int getStock() { 
        return stock; 
    }

    public void decreaseStock() {
        if (this.stock > 0) {
            this.stock--;
        }
    }

    public void displayInfo() {
        System.out.println("Nama Event : " + name);
        System.out.printf("Harga      : Rp%,.0f\n", price);
        System.out.println("Stok       : " + stock);
    }
}
