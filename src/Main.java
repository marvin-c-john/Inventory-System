import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

void main() {

    FileManager fileManager = new FileManager("inventory_save.txt");
    Inventory inventory = new Inventory();

    // Gespeichertes Inventar
    try {
        List<String> linesFromFile = fileManager.readLines();

        for (String line : linesFromFile) {
            String[] parts = line.split(";");

            if (parts.length == 4) {
                String id = parts[0];
                String name = parts[1];
                int stock = Integer.parseInt(parts[2]);
                double price = Double.parseDouble(parts[3]);
                Product loadedProduct = new Product(id, name, stock, price);
                inventory.addProduct(loadedProduct);
            }
        }

        System.out.println("Erfolgreich geladen. Aktueller Lagerbestand:");
        inventory.displayProducts();
        System.out.println("---------------------------------------------\n");

    } catch (IOException e) {
        System.out.println("Fehler beim Laden: " + e.getMessage());
    }



    // Arbeitsbreich (Hinzufügen, Löschen, Bearbeiten)




    Product product1 = new Product("iPhone 17", 100,749.65);
    Product product2 = new Product("Apple Watch", 30,230);
    inventory.addProduct(product1);
    inventory.addProduct(product2);






    System.out.println("Inventar nach Bearbeitung:");
    inventory.displayProducts();
    System.out.println("---------------------------------------------");



    //Speichern
    try {
        List<String> linesToSave = new ArrayList<>();

        for (Product p : inventory.getProducts().values()) {
            linesToSave.add(p.toFileString());
        }

        fileManager.saveLines(linesToSave);
        System.out.println("Erfolgreich gespeichert");

    } catch (IOException e) {
        System.out.println("Fehler beim Speichern: " + e.getMessage());
    }
}
