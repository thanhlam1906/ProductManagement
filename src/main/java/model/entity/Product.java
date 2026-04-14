package model.entity;

import java.sql.Date;

public class Product {
    private int productId;
    private String productName;
    private float productPrice;
    private String productTitle;
    private Date productCreated;
    private String productCatalog;
    private boolean productStatus;

    public Product() {}


    public Product(int productId, String productName, float productPrice,
                   String productTitle, Date productCreated,
                   String productCatalog, boolean productStatus) {
        this.productId = productId;
        this.productName = productName;
        this.productPrice = productPrice;
        this.productTitle = productTitle;
        this.productCreated = productCreated;
        this.productCatalog = productCatalog;
        this.productStatus = productStatus;
    }

    public int getProductId() {
        return productId;
    }
    public void setProductId(int productId) {
        this.productId = productId;
    }

    public String getProductName() {
        return productName;
    }
    public void setProductName(String productName) {
        this.productName = productName;
    }

    public float getProductPrice() {
        return productPrice;
    }
    public void setProductPrice(float productPrice) {
        this.productPrice = productPrice;
    }

    public String getProductTitle() {
        return productTitle;
    }
    public void setProductTitle(String productTitle) {
        this.productTitle = productTitle;
    }

    public Date getProductCreated() {
        return productCreated;
    }
    public void setProductCreated(Date productCreated) {
        this.productCreated = productCreated;
    }

    public String getProductCatalog() {
        return productCatalog;
    }
    public void setProductCatalog(String productCatalog) {
        this.productCatalog = productCatalog;
    }

    public boolean isProductStatus() {
        return productStatus;
    }
    public void setProductStatus(boolean productStatus) {
        this.productStatus = productStatus;
    }

    // toString để hiển thị thông tin sản phẩm
    @Override
    public String toString() {
        return "Product{" +
                "productId=" + productId +
                ", productName='" + productName + '\'' +
                ", productPrice=" + productPrice +
                ", productTitle='" + productTitle + '\'' +
                ", productCreated=" + productCreated +
                ", productCatalog='" + productCatalog + '\'' +
                ", productStatus=" + productStatus +
                '}';
    }
}




//Product_Id  serial PRIMARY KEY,
//Product_Name VARCHAR(100) NOT NULL UNIQUE,
//Product_Price FLOAT NOT NULL CHECK (Product_Price > 0),
//Product_Title VARCHAR(200) NOT NULL,
//Product_created DATE NOT NULL,
//Product_catalog VARCHAR(100) NOT NULL,
//Product_Status BIT(1) DEFAULT b'1'