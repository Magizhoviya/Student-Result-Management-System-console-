package JdbcExample;

import java.sql.*;
import java.util.Scanner;

public class DeleteStudent {
    public static void delete() {
        String url = "jdbc:mysql://localhost:3306/student";
        String user = "root";
        String password = "Oviya#";

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Student ID to Delete: ");
        int id = sc.nextInt();

        String sql = "DELETE FROM student WHERE `stud id` = ?";

        try (Connection conn = DriverManager.getConnection(url, user, password);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, id);

            int rows = pstmt.executeUpdate();

            if (rows > 0)
                System.out.println("Student Deleted Successfully!");
            else
                System.out.println("No such student found.");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
