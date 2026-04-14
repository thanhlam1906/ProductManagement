package business;

import dao.ProductDAO;
import dao.impl.ProductDAOImpl;
import model.dto.ProductDTO;
import model.entity.Product;

import java.util.ArrayList;
import java.util.List;

public class ProductManager {
    private final ProductDAO dao;

    public ProductManager() {
        dao = new ProductDAOImpl();
    }

    public List<ProductDTO> listAllProducts(){
        return toDTOs(dao.listAllProduct());
    }

    public boolean addBook(ProductDTO product){
        return addProduct(product);
    }

    public boolean addProduct(ProductDTO product) {
        if (!isValid(product)) {
            return false;
        }
        return dao.addProduct(toEntity(product));
    }

    public boolean updateProduct(ProductDTO product) {
        if (!isValid(product) || product.getProductId() <= 0) {
            return false;
        }
        return dao.updateProduct(toEntity(product));
    }

    public boolean deleteProduct(int productId) {
        if (productId <= 0) {
            return false;
        }
        return dao.deleteProduct(String.valueOf(productId));
    }

    public List<ProductDTO> searchProductById(int productId) {
        if (productId <= 0) {
            return new ArrayList<>();
        }
        return toDTOs(dao.searchProductById(productId));
    }

    public List<ProductDTO> searchProductByName(String productName) {
        if (!hasText(productName)) {
            return new ArrayList<>();
        }
        return toDTOs(dao.searchProductByName(productName.trim()));
    }

    private boolean isValid(ProductDTO product) {
        if (product == null) {
            return false;
        }
        return hasText(product.getProductName())
                && hasText(product.getProductTitle())
                && hasText(product.getProductCatalog())
                && product.getProductPrice() > 0
                && product.getProductCreated() != null;
    }

    private boolean hasText(String value) {
        return value != null && !value.trim().isEmpty();
    }

    private Product toEntity(ProductDTO product) {
        return new Product(product.getProductId(), product.getProductName(), product.getProductPrice(), product.getProductTitle(), product.getProductCreated(), product.getProductCatalog(), product.isProductStatus());
    }

    private List<ProductDTO> toDTOs(List<Product> products) {
        List<ProductDTO> dtos = new ArrayList<>();
        if (products == null) {
            return dtos;
        }
        for (Product product : products) {
            dtos.add(new ProductDTO(product.getProductId(), product.getProductName(), product.getProductPrice(), product.getProductTitle(), product.getProductCreated(), product.getProductCatalog(), product.isProductStatus()));
        }
        return dtos;
    }
}
