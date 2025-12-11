package JdbcExample;

import java.sql.*;
import java.util.Scanner;

public class SearchByName {
    public static void search() {
        String url = "jdbc:mysql://localhost:3306/student";
        String user = "root";
        String password = "Oviya#";

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Student Name: ");
        String nameInput = sc.nextLine();

        String sql = "SELECT * FROM student WHERE `stud name` = ?";

        try (Connection conn = DriverManager.getConnection(url, user, password);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, nameInput);
            ResultSet rs = pstmt.executeQuery();

            if (!rs.next()) {
                System.out.println("Student not found.");
                return;
            }

            do {
                System.out.println("ID: " + rs.getInt("stud id") +
                        ", Name: " + rs.getString("stud name") +
                        ", Age: " + rs.getInt("stud age") +
                        ", Dept: " + rs.getString("stud dept"));
            } while (rs.next());

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
