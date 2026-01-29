import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String[] studentList = new String[100];
        int size = 0;
        int choice;

        do {
            System.out.println("\n===== MENU QUẢN LÝ MSSV =====");
            System.out.println("1. Hiển thị danh sách MSSV");
            System.out.println("2. Thêm MSSV (Regex)");
            System.out.println("3. Cập nhật MSSV ");
            System.out.println("4. Xóa MSSV");
            System.out.println("5. Tìm kiếm MSSV");
            System.out.println("6. Thoát");
            System.out.print("Chọn: ");

            choice = Integer.parseInt(sc.nextLine());

            switch (choice) {

                case 1:
                    if (size == 0) {
                        System.out.println("Danh sách MSSV rỗng");
                    } else {
                        System.out.println("Danh sách MSSV:");
                        for (int i = 0; i < size; i++) {
                            System.out.println((i + 1) + ". " + studentList[i]);
                        }
                    }
                    break;

                case 2:
                    if (size == 100) {
                        System.out.println("Danh sách đã đầy");
                        break;
                    }

                    String newStudentID;
                    while (true) {
                        System.out.print("Nhập MSSV: ");
                        newStudentID = sc.nextLine();

                        if (newStudentID.matches("^B\\d{7}$")) {
                            break;
                        } else {
                            System.out.println("Sai định dạng mssv");
                        }
                    }
                    studentList[size] = newStudentID;
                    size++;
                    System.out.println("Thêm MSSV thành công");
                    break;

                case 3:
                    break;

                case 4:
                    if (size == 0) {
                        System.out.println("Danh sách rỗng");
                        break;
                    }
                    System.out.print("Nhập Student ID cần xóa: ");
                    String deleteStudentID = sc.nextLine();

                    int index = -1;
                    for (int i = 0; i < size; i++) {
                        if (studentList[i].equals(deleteStudentID)) {
                            index = i;
                            break;
                        }
                    }

                    if (index == -1) {
                        System.out.println("Không tìm thấy Student ID");
                    } else {
                        for (int i = index; i < size - 1; i++) {
                            studentList[i] = studentList[i + 1];
                        }
                        studentList[size - 1] = null;
                        size--;
                        System.out.println("Xóa Student ID thành công");
                    }
                    break;

                case 5:
                    break;

                case 6:
                    System.out.println("Thoát chương trình");
                    break;

                default:
                    System.out.println("Lựa chọn không hợp lệ");
            }

        } while (choice != 0);
    }
}
