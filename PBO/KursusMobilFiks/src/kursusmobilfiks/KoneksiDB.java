package kursusmobilfiks;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class KoneksiDB {

    public static Connection getConnection() {
        try {
            Class.forName("org.postgresql.Driver");

            String url = "jdbc:postgresql://localhost:5432/kursus_mobil";
            String user = "postgres";
            String pass = "201205"; // ganti

            Connection con = DriverManager.getConnection(url, user, pass);
            return con;

        } catch (ClassNotFoundException | SQLException e) {
            return null;
        }
    }
}
