import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Product> produits = new ArrayList<>();
        ProductManagement pm = new ProductManagement();

        Product p1 = pm.createProduct(() -> new Product(3, "Clavier", 85.5));
        Product p2 = pm.createProduct(() -> new Product(1, "Écran", 450.0));
        Product p3 = pm.createProduct(() -> new Product(2, "Souris", 35.0));

        produits.add(p1);
        produits.add(p2);
        produits.add(p3);

        pm.displayProducts(produits, p -> System.out.println(p));

        pm.displayProductsByFilter(produits, p -> p.getPrix() > 50, p -> System.out.println(p));

        String noms = pm.returnProductsNames(produits, Product::getNom);
        System.out.println(noms);

        pm.sortProductsById(produits, Comparator.comparingInt(Product::getId));
        pm.displayProducts(produits, p -> System.out.println(p));
    }
}
