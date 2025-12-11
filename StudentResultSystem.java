package JdbcExample;

import java.util.Scanner;

public class StudentResultSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;

        while (true) {
            System.out.println("\n===== Student Result Management System =====");
            System.out.println("1. Add Student Result");
            System.out.println("2. Retrieve All Students");
            System.out.println("3. Search Student by Name");
            System.out.println("4. Search Students by Department");
            System.out.println("5. Update Student Marks");
            System.out.println("6. Delete Student");
            System.out.println("7. Exit");
            System.out.print("Enter choice: ");

            choice = sc.nextInt();
            sc.nextLine(); // flush

            switch (choice) {
                case 1 -> AddStudent.add();
                case 2 -> retrievestudent.getAll();
                case 3 -> SearchByName.search();
                case 4 -> Searchbydept.searchDept();
                case 5 -> UpdateMarks.update();
                case 6 -> DeleteStudent.delete();
                case 7 -> {
                    System.out.println("Thank you! Exiting...");
                    return;
                }
                default -> System.out.println("Invalid choice! Try again.");
            }
        }
    }
}
