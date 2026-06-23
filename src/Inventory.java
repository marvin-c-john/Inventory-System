import java.util.ArrayList;
import java.util.HashMap;
import java.util.UUID;

public class Inventory {

    private final HashMap<String, Product> products = new HashMap<>();

    public void addProduct(Product product){
        products.put(product.getId(),product);
    }

    public void removeProduct(String id){
        products.remove(id);
    }

    public boolean findProduct(String id){
        boolean result = false;
        Product product1 = products.get(id);
        String name = product1.getName();

        if(products.containsKey(id)){
            result = true;

            System.out.println(name + " are in inventory");
        }
        return result;
    }

    public void displayProducts(){
        for(Product product: products.values()){
            System.out.println(product.toString());
        }
    }

    public void updateStock(String id, int amount){
       Product product = products.get(id);
       product.setStock(amount);
    }

    public HashMap<String, Product> getProducts() {
        return products;
    }

}





