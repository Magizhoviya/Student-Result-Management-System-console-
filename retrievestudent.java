package JdbcExample;

import java.sql.*;

public class retrievestudent {
    public static void getAll() {
        String url = "jdbc:mysql://localhost:3306/student";
        String user = "root";
        String password = "Oviya#";

        String sql = "SELECT * FROM student";

        try (Connection conn = DriverManager.getConnection(url, user, password);
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                System.out.println(
                        rs.getInt("stud id") + " | "
                        + rs.getString("stud name") + " | "
                        + rs.getInt("stud age") + " | "
                        + rs.getString("stud dept") + " | "
                        + rs.getInt("mark1") + ", "
                        + rs.getInt("mark2") + ", "
                        + rs.getInt("mark3")
                );
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
