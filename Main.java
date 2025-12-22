package commonSMS;

import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        iStudentImplement repo = new iStudentImplement();
        
        Scanner scanner = new Scanner(System.in);
              
        showStudents(repo);
        addStudent(repo, scanner);
        updateStudent(repo, scanner);
    }
    
    public static void showStudents(iStudentReadable reader) {
        System.out.println("Danh sach sinh vien.");
        List<Student> list = reader.findAll();
        
        if (list.isEmpty()) {
            System.out.println("Danh sach rong");
        } else {
            for (Student s : list) {
                System.out.println(s.toString()); 
            }
        }
    }

    public static void addStudent(iStudentWriteable writer, Scanner scanner) {
        System.out.println("Them sinh vien moi");
        System.out.print("Nhap MSV: ");
        String msv = scanner.nextLine();
        System.out.print("Nhap ho ten: ");
        String name = scanner.nextLine();
        
        writer.add(new Student(msv, name));
        System.out.println("Da them thanh cong");
    }

    public static void updateStudent(iStudentWriteable writer, Scanner scanner) {
        System.out.println("Sua thong tin sinh vien");
        System.out.print("Nhap MSV can sua: ");
        String msv = scanner.nextLine();
        
        System.out.print("Nhap ho ten moi: ");
        String newName = scanner.nextLine();
        
        writer.modify(msv, newName);
        System.out.println("Cap nhat thanh cong");
    }
}