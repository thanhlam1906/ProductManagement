package dao.impl;

import dao.ProductDAO;
import db.DBUtility;
import model.entity.Product;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProductDAOImpl implements ProductDAO {

    @Override
    public boolean addProduct(Product product) {
        String sql = "Call add_product(?,?,?,?,?,?)";
        try(Connection con = DBUtility.getConnection(); CallableStatement cs = con.prepareCall(sql)){
            cs.setString(1, product.getProductName());
            cs.setFloat(2, product.getProductPrice());
            cs.setString(3, product.getProductTitle());
            cs.setDate(4, product.getProductCreated());
            cs.setString(5, product.getProductCatalog());
            cs.setBoolean(6, product.isProductStatus());
            cs.execute();
            return true;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public boolean updateProduct(Product product) {
        String sql = "Call update_product(?,?,?,?,?,?,?)";
        try (Connection con = DBUtility.getConnection(); CallableStatement cs = con.prepareCall(sql)) {
            cs.setInt(1, product.getProductId());
            cs.setString(2, product.getProductName());
            cs.setFloat(3, product.getProductPrice());
            cs.setString(4, product.getProductTitle());
            cs.setDate(5, product.getProductCreated());
            cs.setString(6, product.getProductCatalog());
            cs.setBoolean(7, product.isProductStatus());
            cs.execute();
            return true;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public boolean deleteProduct(String id) {
        String sql = "Call delete_product(?)";
        try (Connection con = DBUtility.getConnection(); CallableStatement cs = con.prepareCall(sql)) {
            cs.setInt(1, Integer.parseInt(id));
            cs.execute();
            return true;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<Product> listAllProduct() {
        List<Product> products = new ArrayList<>();
        String sql = "Select * from get_all_products()";
        try(Connection con = DBUtility.getConnection(); PreparedStatement ps = con.prepareStatement(sql); ResultSet rs = ps.executeQuery()){
            while (rs.next()){
                products.add(mapProduct(rs));
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return products;
    }

    @Override
    public List<Product> searchProductById(int productId) {
        List<Product> products = new ArrayList<>();
        String sql = "Select * from get_all_products() where Product_Id = ?";
        try (Connection con = DBUtility.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, productId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    products.add(mapProduct(rs));
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return products;
    }

    @Override
    public List<Product> searchProductByName(String productName) {
        List<Product> products = new ArrayList<>();
        String sql = "Select * from get_all_products() where lower(Product_Name) like lower(?)";
        try (Connection con = DBUtility.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, "%" + productName + "%");
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    products.add(mapProduct(rs));
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return products;
    }

    @Override
    public boolean checkCatalogExist(String catalogName) {
        String sql = "Select exists(select 1 from get_all_products() where Product_catalog = ?)";
        try (Connection con = DBUtility.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, catalogName);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getBoolean(1);
                }
            }
            return false;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<Product> countProductByCatalog() {
        List<Product> products = new ArrayList<>();
        String sql = "Select Product_catalog, count(*) as Product_Count from get_all_products() group by Product_catalog order by Product_catalog";
        try (Connection con = DBUtility.getConnection(); PreparedStatement ps = con.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                String catalog = rs.getString("Product_catalog");
                int count = rs.getInt("Product_Count");
                products.add(new Product(count, null, 0, null, null, catalog, true));
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return products;
    }

    private Product mapProduct(ResultSet rs) throws SQLException {
        Product product = new Product();
        product.setProductId(rs.getInt("Product_Id"));
        product.setProductName(rs.getString("Product_Name"));
        product.setProductPrice(rs.getFloat("Product_Price"));
        product.setProductTitle(rs.getString("Product_Title"));
        product.setProductCreated(rs.getDate("Product_created"));
        product.setProductCatalog(rs.getString("Product_catalog"));
        product.setProductStatus(rs.getBoolean("Product_Status"));
        return product;
    }
}
