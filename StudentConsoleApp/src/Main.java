import dao.StudentDAO;
import model.Student;
import util.NameUtils;
import util.Validation;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static final Scanner sc = new Scanner(System.in);
    private static final StudentDAO dao = new StudentDAO();

    public static void main(String[] args) {
        while (true) {
            showMenu();
            String choice = sc.nextLine().trim();
            switch (choice) {
                case "1": addStudent(); break;
                case "2": updateStudent(); break;
                case "3": deleteStudent(); break;
                case "4": listAll(); break;
                case "5": listByClass(); break;
                case "6": listByMajor(); break;
                case "7": listByGpaDesc(); break;
                case "8": listByBirthMonth(); break;
                case "9": System.out.println("Thoát."); return;
                default: System.out.println("Lựa chọn không hợp lệ!");
            }
            System.out.println("\nNhấn Enter để tiếp tục...");
            sc.nextLine();
        }
    }

    private static void showMenu() {
        System.out.println("===== QUẢN LÝ SINH VIÊN =====");
        System.out.println("1) Thêm sinh viên");
        System.out.println("2) Sửa sinh viên");
        System.out.println("3) Xóa sinh viên");
        System.out.println("4) In tất cả sinh viên");
        System.out.println("5) In sinh viên theo lớp sinh hoạt");
        System.out.println("6) In sinh viên theo ngành (CNTT/KTPM)");
        System.out.println("7) In sinh viên sắp xếp theo GPA giảm dần");
        System.out.println("8) In sinh viên sinh trong tháng (1-12)");
        System.out.println("9) Thoát");
        System.out.print("Chọn: ");
    }

    private static void addStudent() {
        try {
            System.out.print("Mã SV (10 chữ số): ");
            String id = sc.nextLine().trim();

            System.out.print("Họ tên: ");
            String fullName = NameUtils.normalizeFullName(sc.nextLine());

            System.out.print("Ngày sinh (yyyy-MM-dd): ");
            LocalDate dob = LocalDate.parse(sc.nextLine().trim());

            System.out.print("Ngành (CNTT/KTPM): ");
            String major = sc.nextLine().trim().toUpperCase();

            System.out.print("Điểm TB [0..10]: ");
            double gpa = Double.parseDouble(sc.nextLine().trim());

            System.out.print("Lớp sinh hoạt: ");
            String classCode = sc.nextLine().trim();

            // validations
            if (!Validation.isValidMajor(major)) {
                System.out.println("Ngành chỉ được CNTT hoặc KTPM.");
                return;
            }
            if (!Validation.isValidIdForMajor(id, major)) {
                System.out.println("Mã SV phải 10 chữ số và phù hợp ngành (455105xxxx cho CNTT, 455109xxxx cho KTPM).");
                return;
            }
            if (!Validation.isValidDob(dob)) {
                System.out.println("Ngày sinh không hợp lệ hoặc tuổi không trong [15, 110].");
                return;
            }
            if (!Validation.isValidGpa(gpa)) {
                System.out.println("GPA phải trong [0.0, 10.0].");
                return;
            }

            Student s = new Student(id, fullName, dob, major, gpa, classCode);
            if (dao.insert(s)) System.out.println("Thêm thành công.");
            else System.out.println("Thêm thất bại.");
        } catch (DateTimeParseException e) {
            System.out.println("Sai định dạng ngày (yyyy-MM-dd).");
        } catch (NumberFormatException e) {
            System.out.println("Điểm TB phải là số.");
        }
    }

    private static void updateStudent() {
        try {
            System.out.print("Nhập mã SV cần sửa: ");
            String id = sc.nextLine().trim();

            System.out.print("Họ tên mới: ");
            String fullName = NameUtils.normalizeFullName(sc.nextLine());

            System.out.print("Ngày sinh mới (yyyy-MM-dd): ");
            LocalDate dob = LocalDate.parse(sc.nextLine().trim());

            System.out.print("Ngành mới (CNTT/KTPM): ");
            String major = sc.nextLine().trim().toUpperCase();

            System.out.print("GPA mới [0..10]: ");
            double gpa = Double.parseDouble(sc.nextLine().trim());

            System.out.print("Lớp sinh hoạt mới: ");
            String classCode = sc.nextLine().trim();

            if (!Validation.isValidMajor(major) ||
                !Validation.isValidDob(dob) ||
                !Validation.isValidGpa(gpa) ||
                !Validation.isValidIdForMajor(id, major)) {
                System.out.println("Dữ liệu không hợp lệ.");
                return;
            }

            Student s = new Student(id, fullName, dob, major, gpa, classCode);
            if (dao.update(s)) System.out.println("Sửa thành công.");
            else System.out.println("Sửa thất bại (không tìm thấy mã SV?).");
        } catch (Exception e) {
            System.out.println("Lỗi sửa: " + e.getMessage());
        }
    }

    private static void deleteStudent() {
        System.out.print("Nhập mã SV cần xóa: ");
        String id = sc.nextLine().trim();
        if (dao.delete(id)) System.out.println("Xóa thành công.");
        else System.out.println("Xóa thất bại (không tìm thấy).");
    }

    private static void listAll() {
        List<Student> list = dao.findAll();
        printList("TẤT CẢ SINH VIÊN", list);
    }

    private static void listByClass() {
        System.out.print("Nhập lớp sinh hoạt: ");
        String classCode = sc.nextLine().trim();
        List<Student> list = dao.findByClass(classCode);
        printList("SV LỚP " + classCode, list);
    }

    private static void listByMajor() {
        System.out.print("Nhập ngành (CNTT/KTPM): ");
        String major = sc.nextLine().trim().toUpperCase();
        List<Student> list = dao.findByMajor(major);
        printList("SV NGÀNH " + major, list);
    }

    private static void listByGpaDesc() {
        List<Student> list = dao.findAllOrderByGpaDesc();
        printList("SV THEO GPA GIẢM DẦN", list);
    }

    private static void listByBirthMonth() {
        try {
            System.out.print("Nhập tháng (1-12): ");
            int m = Integer.parseInt(sc.nextLine().trim());
            List<Student> list = dao.findByBirthMonth(m);
            printList("SV SINH THÁNG " + m, list);
        } catch (NumberFormatException e) {
            System.out.println("Tháng phải là số 1-12.");
        }
    }

    private static void printList(String title, List<Student> list) {
        System.out.println("\n=== " + title + " ===");
        if (list.isEmpty()) {
            System.out.println("(Không có dữ liệu)");
            return;
        }
        System.out.println("ID        | HỌ TÊN                   | NGÀY SINH  | NGÀNH | GPA  | LỚP");
        for (Student s : list) System.out.println(s);
    }
}
