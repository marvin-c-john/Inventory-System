import java.util.UUID;

public class Product {

    private String id;
    private String name;
    private int stock;
    private double price;


    public Product( String name, int stock, double price) {
        this.id = UUID.randomUUID().toString();
        this.name = name;
        this.stock = stock;
        this.price = price;
    }

    public Product(String id, String name, int stock, double price) {
        this.id = id; // Nutzt die geladene, alte ID
        this.name = name;
        this.stock = stock;
        this.price = price;
    }


    public String toFileString() {
        return this.id + ";" + this.name + ";" + this.stock + ";" + this.price;
    }

    public int increaseStock(int amount){
       return  stock += amount;
    }

    public int decreaseStock(int amount){
      return   stock -= amount;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getPrice() {
        return price;
    }


    public void setPrice(double price) {
        this.price = price;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public String getId() {
        return id;
    }


    @Override
    public String toString(){
        return "name= " + name + ", price=" + price  + ", stock=" + stock + " id=" + id;
    }

}
