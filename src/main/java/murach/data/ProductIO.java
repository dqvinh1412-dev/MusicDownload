package murach.data;

import murach.business.Product;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;

public class ProductIO {
    public static ArrayList<Product> getProducts(String path) throws IOException {
        ArrayList<Product> products = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(path))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) {
                    continue;
                }
                String[] fields = line.split("\\|", -1);
                if (fields.length == 4) {
                    products.add(new Product(fields[0], fields[1], fields[2], fields[3]));
                }
            }
        }
        return products;
    }

    public static Product getProduct(String code, ArrayList<Product> products) {
        for (Product product : products) {
            if (product.getCode().equals(code)) {
                return product;
            }
        }
        return null;
    }
}
