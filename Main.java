package bai1303;

import java.util.Scanner;

public class Main {
    private static Scanner scanner = new Scanner(System.in);
    private static InvoiceManager manager = new InvoiceManager();

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n*************** MENU QUẢN LÝ HÓA ĐƠN ***************");
            System.out.println("1. Thêm hóa đơn");
            System.out.println("2. Sửa hóa đơn");
            System.out.println("3. Xóa hóa đơn");
            System.out.println("4. Hiển thị danh sách hóa đơn");
            System.out.println("5. Thoát");
            System.out.print("Lựa chọn của bạn: ");
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    String maHD = getValidString("Nhập mã hóa đơn: ");
                    double soTien = getValidDouble("Nhập số tiền: ");
                    manager.add(new Invoice(maHD, soTien));
                    break;

                case "2":
                    manager.display(); // Hiển thị để người dùng chọn ID
                    int updateId = getValidInt("Nhập id hóa đơn cần sửa: ");
                    int updateIndex = manager.findIndexById(updateId);

                    if (updateIndex != -1) {
                        String newMaHD = getValidString("Nhập mã hóa đơn mới: ");
                        double newSoTien = getValidDouble("Nhập số tiền mới: ");
                        // Giữ nguyên ID cũ, cập nhật dữ liệu mới
                        manager.update(updateIndex, new Invoice(updateId, newMaHD, newSoTien));
                    } else {
                        System.out.println("Không tìm thấy hóa đơn nào có id = " + updateId);
                    }
                    break;

                case "3":
                    manager.display();
                    int deleteId = getValidInt("Nhập id hóa đơn cần xóa: ");
                    int deleteIndex = manager.findIndexById(deleteId);

                    if (deleteIndex != -1) {
                        manager.delete(deleteIndex);
                    } else {
                        System.out.println("Không tìm thấy hóa đơn nào có id = " + deleteId);
                    }
                    break;

                case "4":
                    manager.display();
                    break;

                case "5":
                    System.exit(0);
                    break;

                default:
                    System.out.println("Lựa chọn không hợp lệ, vui lòng thử lại!");
            }
        }
    }

    // --- Các hàm tiện ích để Validate dữ liệu đầu vào ---

    private static String getValidString(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            if (input.isEmpty()) {
                System.out.println("Vui lòng ko để trống !");
            } else {
                return input;
            }
        }
    }

    private static double getValidDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                double value = Double.parseDouble(scanner.nextLine().trim());
                if (value < 0) {
                    System.out.println("Vui lòng nhập số thực >= 0 !");
                } else {
                    return value;
                }
            } catch (NumberFormatException e) {
                System.out.println("Vui lòng nhập số thực >= 0 !");
            }
        }
    }

    private static int getValidInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Vui lòng nhập một số nguyên hợp lệ!");
            }
        }
    }
}