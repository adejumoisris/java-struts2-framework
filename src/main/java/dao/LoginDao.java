package dao;

import dbutil.DBUtil;
import pojo.LoginInfo;

import java.sql.*;

public class LoginDao {
    public static boolean isUserValid(LoginInfo userDetails)
    {
        boolean validStatus = false;
        try
        {
            Connection conn = DBUtil.getConnection();
            Statement st= conn.createStatement();
            ResultSet rs= st.executeQuery("SELECT * FROM login_info WHERE user_name = '"+userDetails.getUserName()+"' AND password = '"+userDetails.getPassword()+"'");

            System.out.println("SQL: SELECT * FROM login_info WHERE user_name='"
                    + userDetails.getUserName() + "' AND password='" + userDetails.getPassword() + "'");

            while(rs.next())
            {
                validStatus = true;
            }


            DBUtil.closeConnection(conn);

        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
        return validStatus;

    }


}
