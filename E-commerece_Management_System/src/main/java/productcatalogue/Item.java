package productcatalogue;

public class Item {
    private static int nextId = 1;
    private final int id;
    private String name;
    private double price;
    private int quantity;

    public Item(String name, double price, int quantity) {
        this.id = nextId++;
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public double getPrice() { return price; }
    public int getQuantity() { return quantity; }

    public void setName(String name) { this.name = name; }
    public void setPrice(double price) { this.price = price; }
    public void setQuantity(int quantity) { this.quantity = quantity; }

    @Override
    public String toString() {
        return String.format("ID:%d  Name:%s  Price:%.2f  Qty:%d", id, name, price, quantity);
    }
}
