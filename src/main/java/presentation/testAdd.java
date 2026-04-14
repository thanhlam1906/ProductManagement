package presentation;

import business.ProductManager;
import model.dto.ProductDTO;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class testAdd {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ProductManager pm = new ProductManager();
        List<ProductDTO> p = new ArrayList<>();
        for(ProductDTO prodt : pm.listAllProducts()){
            System.out.println(prodt);
        }

    }
}
