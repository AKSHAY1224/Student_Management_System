import java.util.List;
import java.util.Scanner;

import dao.StudentDAO;
import model.Student;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        StudentDAO dao = new StudentDAO();

        while (true) {
            System.out.println("\n====== Student Management System ======");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Search Student by Roll No");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {

                case 1:
                    System.out.print("Enter Roll No: ");
                    String roll = sc.nextLine();

                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Course: ");
                    String course = sc.nextLine();

                    System.out.print("Enter Age: ");
                    int age = sc.nextInt();
                    sc.nextLine();

                    Student s = new Student(roll, name, course, age);

                    if (dao.addStudent(s))
                        System.out.println("✔ Student added successfully!");
                    else
                        System.out.println("❌ Failed to add student.");
                    break;

                case 2:
                    List<Student> list = dao.getAllStudents();
                    System.out.println("\n===== All Students =====");

                    if (list.isEmpty()) {
                        System.out.println("No records found.");
                    } else {
                        for (Student st : list) {
                            System.out.println(st);
                        }
                    }
                    break;

                case 3:
                    System.out.print("Enter Roll No: ");
                    String searchRoll = sc.nextLine();

                    Student found = dao.getStudentByRollNo(searchRoll);

                    if (found != null)
                        System.out.println("Found: " + found);
                    else
                        System.out.println("❌ No student found.");
                    break;

                case 4:
                    System.out.print("Enter Roll No to Update: ");
                    String upRoll = sc.nextLine();

                    Student existing = dao.getStudentByRollNo(upRoll);

                    if (existing == null) {
                        System.out.println("❌ Student not found.");
                    } else {
                        System.out.print("Enter New Name: ");
                        existing.setName(sc.nextLine());

                        System.out.print("Enter New Course: ");
                        existing.setCourse(sc.nextLine());

                        System.out.print("Enter New Age: ");
                        existing.setAge(sc.nextInt());
                        sc.nextLine();

                        if (dao.updateStudent(existing))
                            System.out.println("✔ Student updated successfully!");
                        else
                            System.out.println("❌ Update failed.");
                    }
                    break;

                case 5:
                    System.out.print("Enter Roll No to Delete: ");
                    String del = sc.nextLine();

                    if (dao.deleteStudent(del))
                        System.out.println("✔ Student deleted!");
                    else
                        System.out.println("❌ Deletion failed.");
                    break;

                case 6:
                    System.out.println("Exiting...");
                    sc.close();
                    System.exit(0);

                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }
}
