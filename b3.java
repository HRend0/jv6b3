import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class b3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<String> dsBienSo = new ArrayList<>();
        int chon;

        do {
            System.out.println("\n****************** QUẢN LÝ BIỂN SỐ XE ******************");
            System.out.println("1. Thêm các biển số xe");
            System.out.println("2. Hiển thị danh sách biển số xe");
            System.out.println("3. Tìm kiếm biển số xe");
            System.out.println("4. Tìm biển số xe theo mã tỉnh");
            System.out.println("5. Sắp xếp biển số xe tăng dần");
            System.out.println("6. Thoát");
            System.out.print("Lựa chọn của bạn: ");
            chon = sc.nextInt();
            sc.nextLine(); // Đọc bỏ dòng thừa

            switch (chon) {
                case 1:
                    System.out.print("Nhập số lượng biển số muốn thêm: ");
                    int n = sc.nextInt();
                    sc.nextLine();
                    for (int i = 0; i < n; i++) {
                        System.out.print("Nhập biển số thứ " + (dsBienSo.size() + 1) + " (VD: 30F-123.45): ");
                        dsBienSo.add(sc.nextLine().toUpperCase());
                    }
                    break;

                case 2:
                    if (dsBienSo.isEmpty()) {
                        System.out.println("Danh sách trống!");
                    } else {
                        System.out.println("Danh sách biển số xe: " + dsBienSo);
                    }
                    break;

                case 3:
                    System.out.print("Nhập biển số chính xác cần tìm: ");
                    String tim = sc.nextLine().toUpperCase();
                    if (dsBienSo.contains(tim)) {
                        System.out.println("Tìm thấy biển số " + tim + " trong danh sách.");
                    } else {
                        System.out.println("Không tìm thấy biển số này.");
                    }
                    break;

                case 4:
                    System.out.print("Nhập mã tỉnh cần tìm (VD: 29 hoặc 30): ");
                    String tinh = sc.nextLine();
                    boolean ttinh = false;
                    System.out.println("Kết quả tìm kiếm cho mã tỉnh " + tinh + ":");
                    for (String bs : dsBienSo) {
                        if (bs.startsWith(tinh)) {
                            System.out.println("- " + bs);
                            ttinh = true;
                        }
                    }
                    if (!ttinh) System.out.println("Không có biển số nào thuộc tỉnh này.");
                    break;

                case 5:
                    Collections.sort(dsBienSo);
                    System.out.println("Đã sắp xếp danh sách tăng dần.");
                    break;

                case 6:
                    System.out.println("Kết thúc chương trình!");
                    break;

                default:
                    System.out.println("Lựa chọn không hợp lệ!");
            }
        } while (chon != 6);

        sc.close();
    }
}