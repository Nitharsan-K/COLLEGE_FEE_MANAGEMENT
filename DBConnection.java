import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

    static final String url = "jdbc:mysql://localhost:3306/feesdb";
    static final String user = "root";
    static final String pass = "";

    public static Connection getConnection() {
        Connection con = null;
        try {
            con = DriverManager.getConnection(url, user, pass);
        } catch (Exception e) {
            System.out.println("Connection Error: " + e);
        }
        return con;
    }
}
