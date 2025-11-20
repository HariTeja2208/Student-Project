package com.alpha.Student;

public class StudentMain {

    public static void main(String[] args) {

        StudentOperations ops = new StudentOperationsImplementation();

        boolean running = true;
        java.util.Scanner sc = new java.util.Scanner(System.in);

        while (running) {

            System.out.println("\n===== STUDENT MANAGEMENT =====");
            System.out.println("1. Add Student");
            System.out.println("2. Find Student by ID");
            System.out.println("3. Find Student by Name");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Display All Students");
            System.out.println("7. Exit");

            System.out.print("Enter choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1: ops.addStudent(); break;
                case 2: ops.findStudentById(); break;
                case 3: ops.findStudentByName(); break;
                case 4: ops.updateStudent(); break;
                case 5: ops.deleteStudent(); break;
                case 6: ops.displayAllStudents(); break;
                case 7:
                    running = false;
                    System.out.println("Exiting...");
                    break;
                default:
                    System.out.println("Invalid choice!");
            }
        }

        sc.close();
    }
}
