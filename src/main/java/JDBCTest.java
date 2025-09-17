import java.sql.*;

public class JDBCTest {

    public static void main(String[] args) {

        System.out.println("connecting to database");

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/strutsdb",
                    "root", "password" );
            System.out.println("connection establish");

            Statement st = conn.createStatement();
             // int n =  st.executeUpdate("create table employee(emp_id int, emp_name varchar(20), emp_salary int)");

            //int n =  st.executeUpdate("insert into employee(emp_id,emp_name,emp_salary) values(1,'wasiu',23)");

            int n =  st.executeUpdate("delete from employee where  emp_id=1");

            System.out.println("numbes of rows affected " + n);
            conn.close();




        } catch (ClassNotFoundException | SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
