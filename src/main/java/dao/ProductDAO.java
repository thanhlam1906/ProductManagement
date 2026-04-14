package dao;

import model.entity.Product;

import java.util.List;

public interface ProductDAO {
    boolean addProduct(Product product);
    boolean updateProduct(Product product);
    boolean deleteProduct(String id);
    List<Product> listAllProduct();
    List<Product> searchProductById(int productId);
    List<Product> searchProductByName(String productName);
    boolean checkCatalogExist(String catalogName);
    List<Product> countProductByCatalog();
}
