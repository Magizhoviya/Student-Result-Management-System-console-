package JdbcExample;

import java.sql.*;
import java.util.Scanner;

public class UpdateMarks {

    public static void update() {
        String url = "jdbc:mysql://localhost:3306/student";
        String user = "root";
        String password = "Oviya#";

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Student ID to Update Marks: ");
        int id = sc.nextInt();

        System.out.print("Enter New Mark1: ");
        int m1 = sc.nextInt();

        System.out.print("Enter New Mark2: ");
        int m2 = sc.nextInt();

        System.out.print("Enter New Mark3: ");
        int m3 = sc.nextInt();

        String sql = "UPDATE student SET mark1=?, mark2=?, mark3=? WHERE `stud id`=?";

        try (Connection conn = DriverManager.getConnection(url, user, password);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, m1);
            pstmt.setInt(2, m2);
            pstmt.setInt(3, m3);
            pstmt.setInt(4, id);

            int rows = pstmt.executeUpdate();

            if (rows > 0)
                System.out.println("Marks Updated Successfully!");
            else
                System.out.println("Student not found.");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
