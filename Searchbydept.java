package JdbcExample;

import java.sql.*;
import java.util.Scanner;

public class Searchbydept {

    public static void searchDept() {
        String url = "jdbc:mysql://localhost:3306/student";
        String user = "root";
        String password = "Oviya#";

        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter department (e.g., CSE, IT, ECE): ");
        String deptInput = scanner.nextLine();

        String sql = "SELECT * FROM student WHERE `stud dept` = ?";

        try (Connection conn = DriverManager.getConnection(url, user, password);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, deptInput);
            ResultSet rs = pstmt.executeQuery();

            boolean found = false;

            while (rs.next()) {
                found = true;
                System.out.println(rs.getInt("stud id") + " - " +
                        rs.getString("stud name") + " - " +
                        rs.getInt("stud age") + " - " +
                        rs.getString("stud dept"));
            }

            if (!found) {
                System.out.println("No students found in " + deptInput + ".");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
