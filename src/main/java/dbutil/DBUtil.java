package dbutil;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

// connecting with the database
public class DBUtil {

    public static Connection getConnection(){
        Connection conn = null;

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/strutsdb",
                    "root", "password" );
            System.out.println("connection establish");

        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return conn;
    }

    public static void closeConnection(Connection conn){
        try {
            conn.close();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

}
