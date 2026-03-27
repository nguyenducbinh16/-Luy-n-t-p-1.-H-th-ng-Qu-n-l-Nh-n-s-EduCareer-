package lt1;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    private static final ArrayList<Staff> staffList = new ArrayList<>();
    private static int nextId = 1;
    private static final Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int choice;
        do {
            System.out.println("\n========== QUẢN LÝ NHÂN SỰ TRUNG TÂM GIÁO DỤC ==========");
            System.out.println("1. Thêm mới nhân viên");
            System.out.println("2. Hiển thị danh sách");
            System.out.println("3. Cập nhật thông tin");
            System.out.println("4. Xóa nhân viên");
            System.out.println("5. Thoát");
            System.out.print("Chọn chức năng (1-5): ");

            choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1 -> themMoi();
                case 2 -> hienThiDanhSach();
                case 3 -> capNhat();
                case 4 -> xoaNhanVien();
                case 5 -> System.out.println("Cảm ơn bạn đã sử dụng chương trình!");
                default -> System.out.println("Lựa chọn không hợp lệ!");
            }
        } while (choice != 5);
    }

    private static void themMoi() {
        System.out.print("Chọn loại nhân viên (1: Giảng viên, 2: Nhân viên hành chính): ");
        int type = sc.nextInt();
        sc.nextLine();

        System.out.print("Nhập tên: ");
        String name = sc.nextLine();
        System.out.print("Nhập lương cơ bản: ");
        double baseSalary = sc.nextDouble();

        Staff staff;
        if (type == 1) {
            System.out.print("Nhập số giờ dạy: ");
            int hours = sc.nextInt();
            staff = new Lecturer(nextId++, name, baseSalary, hours);
        } else {
            System.out.print("Nhập bonus: ");
            double bonus = sc.nextDouble();
            staff = new AdminStaff(nextId++, name, baseSalary, bonus);
        }

        staffList.add(staff);
        System.out.println("Thêm mới thành công! ID = " + staff.getId());
    }

    private static void hienThiDanhSach() {
        if (staffList.isEmpty()) {
            System.out.println("Danh sách trống!");
            return;
        }
        System.out.println("\n=== DANH SÁCH NHÂN VIÊN ===");
        for (Staff s : staffList) {
            System.out.println(s);   // Gọi toString() → tự động dùng polymorphism
        }
    }

    private static void capNhat() {
        System.out.print("Nhập ID cần cập nhật: ");
        int id = sc.nextInt();
        sc.nextLine();

        Staff staff = timTheoId(id);
        if (staff == null) {
            System.out.println("Không tìm thấy ID!");
            return;
        }

        System.out.print("Nhập tên mới (bỏ trống nếu giữ nguyên): ");
        String name = sc.nextLine();
        if (!name.isEmpty()) staff.setName(name);

        System.out.print("Nhập lương cơ bản mới (0 nếu giữ nguyên): ");
        double base = sc.nextDouble();
        if (base > 0) staff.setBaseSalary(base);

        // Cập nhật thuộc tính riêng
        if (staff instanceof Lecturer lec) {
            System.out.print("Nhập giờ dạy mới (0 nếu giữ nguyên): ");
            int h = sc.nextInt();
            if (h > 0) lec.setTeachingHours(h);
        } else if (staff instanceof AdminStaff adm) {
            System.out.print("Nhập bonus mới (0 nếu giữ nguyên): ");
            double b = sc.nextDouble();
            if (b > 0) adm.setBonus(b);
        }

        System.out.println("Cập nhật thành công!");
    }

    private static void xoaNhanVien() {
        System.out.print("Nhập ID cần xóa: ");
        int id = sc.nextInt();

        Staff staff = timTheoId(id);
        if (staff != null) {
            staffList.remove(staff);
            System.out.println("Xóa thành công!");
        } else {
            System.out.println("Không tìm thấy ID!");
        }
    }

    private static Staff timTheoId(int id) {
        for (Staff s : staffList) {
            if (s.getId() == id) return s;
        }
        return null;
    }
}