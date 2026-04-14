package presentation;

import business.ProductManager;
import model.dto.ProductDTO;

import java.sql.Date;
import java.util.List;
import java.util.Scanner;

public class Menu {
    public static void main(String[] args) {
        ProductManager manager = new ProductManager();
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n================ QUAN LY SAN PHAM ================");
            System.out.println("1. Them san pham moi");
            System.out.println("2. Cap nhat san pham");
            System.out.println("3. Xoa san pham");
            System.out.println("4. Hien thi danh sach san pham");
            System.out.println("5. Tim san pham theo ID");
            System.out.println("6. Tim san pham theo ten");
            System.out.println("0. Thoat");
            System.out.print("Vui long chon chuc nang (0-6): ");

            int choice;
            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Loi: Ban phai nhap mot so nguyen!");
                continue;
            }

            switch (choice) {
                case 1:
                    addProductMenu(manager, scanner);
                    break;
                case 2:
                    updateProductMenu(manager, scanner);
                    break;
                case 3:
                    deleteProductMenu(manager, scanner);
                    break;
                case 4:
                    listProductMenu(manager);
                    break;
                case 5:
                    searchProductByIdMenu(manager, scanner);
                    break;
                case 6:
                    searchProductByNameMenu(manager, scanner);
                    break;
                case 0:
                    System.out.println("Cam on ban da su dung chuong trinh. Tam biet!");
                    scanner.close();
                    System.exit(0);
                    break;
                default:
                    System.out.println("Loi: Chuc nang khong hop le. Vui long chon tu 0 den 6.");
            }
        }


    }

    private static void listProductMenu(ProductManager manager){
        System.out.println("\n---- Hien Thi Danh Sach San Pham ----");
        try{
            List<ProductDTO> list = manager.listAllProducts();
            if(list.isEmpty()){
                System.out.println("Danh sach rong");
                return;
            }
            printProducts(list);

        } catch (Exception e) {
            throw new RuntimeException(e);
        }

    }
    private static  void addProductMenu(ProductManager manager, Scanner scanner){
        System.out.println("\n---- Them San Pham Moi ----");

        String name = readRequiredLine(scanner, "Nhap ten san pham: ");
        float price = readPositiveFloat(scanner, "Nhap gia san pham: ");
        String title = readRequiredLine(scanner, "Nhap mo ta san pham: ");
        Date created = readDate(scanner, "Nhap ngay tao (yyyy-MM-dd): ");
        String catalog = readRequiredLine(scanner, "Nhap danh muc san pham: ");
        boolean status = readBoolean(scanner);

        ProductDTO dto = new ProductDTO(0, name, price, title, created, catalog, status);
        boolean added = manager.addProduct(dto);

        if (added) {
            System.out.println("Them san pham thanh cong!");
        } else {
            System.out.println("Khong the them san pham. Vui long kiem tra lai du lieu dau vao.");
        }
    }

    private static void updateProductMenu(ProductManager manager, Scanner scanner) {
        System.out.println("\n---- Cap Nhat San Pham ----");
        int id = readPositiveInt(scanner, "Nhap ID san pham can cap nhat: ");
        String name = readRequiredLine(scanner, "Nhap ten san pham moi: ");
        float price = readPositiveFloat(scanner, "Nhap gia san pham moi: ");
        String title = readRequiredLine(scanner, "Nhap mo ta san pham moi: ");
        Date created = readDate(scanner, "Nhap ngay tao moi (yyyy-MM-dd): ");
        String catalog = readRequiredLine(scanner, "Nhap danh muc san pham moi: ");
        boolean status = readBoolean(scanner);

        ProductDTO dto = new ProductDTO(id, name, price, title, created, catalog, status);
        boolean updated = manager.updateProduct(dto);
        if (updated) {
            System.out.println("Cap nhat san pham thanh cong!");
        } else {
            System.out.println("Khong the cap nhat san pham. Vui long kiem tra lai du lieu dau vao.");
        }
    }

    private static void deleteProductMenu(ProductManager manager, Scanner scanner) {
        System.out.println("\n---- Xoa San Pham ----");
        int id = readPositiveInt(scanner, "Nhap ID san pham can xoa: ");
        System.out.print("Ban co chac chan muon xoa san pham nay khong? (y/n): ");
        String confirm = scanner.nextLine().trim().toLowerCase();
        if (!confirm.equals("y") && !confirm.equals("yes")) {
            System.out.println("Da huy xoa san pham.");
            return;
        }

        boolean deleted = manager.deleteProduct(id);
        if (deleted) {
            System.out.println("Xoa san pham thanh cong!");
        } else {
            System.out.println("Khong the xoa san pham.");
        }
    }

    private static void searchProductByIdMenu(ProductManager manager, Scanner scanner) {
        System.out.println("\n---- Tim San Pham Theo ID ----");
        int id = readPositiveInt(scanner, "Nhap ID san pham: ");
        List<ProductDTO> list = manager.searchProductById(id);
        if (list.isEmpty()) {
            System.out.println("Khong tim thay san pham nao.");
            return;
        }
        printProducts(list);
    }

    private static void searchProductByNameMenu(ProductManager manager, Scanner scanner) {
        System.out.println("\n---- Tim San Pham Theo Ten ----");
        String name = readRequiredLine(scanner, "Nhap tu khoa ten san pham: ");
        List<ProductDTO> list = manager.searchProductByName(name);
        if (list.isEmpty()) {
            System.out.println("Khong tim thay san pham nao.");
            return;
        }
        printProducts(list);
    }

    private static void printProducts(List<ProductDTO> list) {
        System.out.println("------------------------------------------------------------------------------------------------");
        System.out.printf("%-5s %-20s %-10s %-25s %-15s %-20s %-10s%n",
                "ID", "TEN", "GIA", "MO TA", "NGAY TAO", "DANH MUC", "TRANG THAI");
        System.out.println("------------------------------------------------------------------------------------------------");
        for (ProductDTO dto : list) {
            System.out.printf("%-5d %-20s %-10.2f %-25s %-15s %-20s %-10s%n",
                    dto.getProductId(),
                    truncate(dto.getProductName(), 20),
                    dto.getProductPrice(),
                    truncate(dto.getProductTitle(), 25),
                    dto.getProductCreated(),
                    truncate(dto.getProductCatalog(), 20),
                    dto.isProductStatus() ? "ON" : "OFF");
        }
        System.out.println("------------------------------------------------------------------------------------------------");
    }

    private static String readRequiredLine(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String value = scanner.nextLine().trim();
            if (!value.isEmpty()) {
                return value;
            }
            System.out.println("Loi: truong nay khong duoc de trong.");
        }
    }

    private static int readPositiveInt(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                int value = Integer.parseInt(scanner.nextLine().trim());
                if (value > 0) {
                    return value;
                }
            } catch (NumberFormatException ignored) {
            }
            System.out.println("Loi: ID phai la so nguyen duong.");
        }
    }

    private static float readPositiveFloat(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                float value = Float.parseFloat(scanner.nextLine().trim());
                if (value > 0) {
                    return value;
                }
            } catch (NumberFormatException ignored) {
            }
            System.out.println("Loi: gia san pham phai la so duong.");
        }
    }

    private static Date readDate(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Date.valueOf(scanner.nextLine().trim());
            } catch (IllegalArgumentException ex) {
                System.out.println("Loi: dinh dang ngay khong hop le. Hay nhap theo yyyy-MM-dd.");
            }
        }
    }

    private static boolean readBoolean(Scanner scanner) {
        while (true) {
            System.out.print("San pham co dang hoat dong khong? (y/n): ");
            String value = scanner.nextLine().trim().toLowerCase();
            if (value.equals("y") || value.equals("yes") || value.equals("true") || value.equals("1")) {
                return true;
            }
            if (value.equals("n") || value.equals("no") || value.equals("false") || value.equals("0")) {
                return false;
            }
            System.out.println("Loi: vui long nhap y/n.");
        }
    }

    private static String truncate(String value, int maxLength) {
        if (value == null) {
            return "";
        }
        if (value.length() <= maxLength) {
            return value;
        }
        return value.substring(0, Math.max(0, maxLength - 3)) + "...";
    }
}
