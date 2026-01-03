import java.util.*;

public class ProductOrderProgram {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Quan ly san pham
        List<Product> productList = new ArrayList<>();

        // Quan ly don hang
        Map<String, Order> orderMap = new HashMap<>();

        while (true) {
            System.out.println("\n========== MENU ==========");
            System.out.println("1. Them san pham");
            System.out.println("2. Xoa san pham");
            System.out.println("3. Hien thi san pham");
            System.out.println("4. Tao don hang");
            System.out.println("5. Them san pham vao don hang");
            System.out.println("6. Hien thi don hang");
            System.out.println("0. Thoat");
            System.out.print("Lua chon cua ban: ");

            try {
                int choice = Integer.parseInt(sc.nextLine());

                switch (choice) {
                    case 1: // Them san pham
                        System.out.print("Nhap ID: ");
                        int id = Integer.parseInt(sc.nextLine());

                        System.out.print("Nhap ten: ");
                        String name = sc.nextLine();

                        System.out.print("Nhap gia: ");
                        double price = Double.parseDouble(sc.nextLine());

                        productList.add(new Product(id, name, price));
                        System.out.println("Them san pham thanh cong.");
                        break;

                    case 2: // Xoa san pham
                        System.out.print("Nhap ID san pham can xoa: ");
                        int removeId = Integer.parseInt(sc.nextLine());

                        boolean removed = productList.removeIf(p -> p.getId() == removeId);
                        if (!removed) {
                            throw new Exception("Xoa san pham khong ton tai!");
                        }
                        System.out.println("Xoa san pham thanh cong.");
                        break;

                    case 3: // Hien thi san pham
                        if (productList.isEmpty()) {
                            System.out.println("Danh sach san pham rong.");
                        } else {
                            productList.forEach(System.out::println);
                        }
                        break;

                    case 4: // Tao don hang
                        System.out.print("Nhap ma don hang: ");
                        String orderId = sc.nextLine();

                        orderMap.put(orderId, new Order(orderMap.size() + 1));
                        System.out.println("Tao don hang thanh cong.");
                        break;

                    case 5: // Them san pham vao don hang
                        System.out.print("Nhap ma don hang: ");
                        String oId = sc.nextLine();

                        Order order = orderMap.get(oId);
                        if (order == null) {
                            throw new Exception("Don hang khong ton tai!");
                        }

                        System.out.print("Nhap ID san pham: ");
                        int pid = Integer.parseInt(sc.nextLine());

                        Product found = null;
                        for (Product p : productList) {
                            if (p.getId() == pid) {
                                found = p;
                                break;
                            }
                        }

                        if (found == null) {
                            throw new Exception("San pham khong ton tai!");
                        }

                        order.addProduct(found);
                        System.out.println("Them san pham vao don hang thanh cong.");
                        break;

                    case 6: // Hien thi don hang
                        System.out.print("Nhap ma don hang: ");
                        String showId = sc.nextLine();

                        Order showOrder = orderMap.get(showId);
                        if (showOrder == null) {
                            throw new Exception("Don hang khong ton tai!");
                        }

                        showOrder.display();
                        break;

                    case 0:
                        System.out.println("Thoat chuong trinh.");
                        sc.close();
                        return;

                    default:
                        System.out.println("Lua chon khong hop le!");
                }

            } catch (NumberFormatException e) {
                System.out.println("Loi: Du lieu nhap khong hop le!");
            } catch (IllegalArgumentException e) {
                System.out.println("Loi: " + e.getMessage());
            } catch (Exception e) {
                System.out.println("Loi: " + e.getMessage());
            }
        }
    }
}
