package org.example.utils;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class JDBCManager {


    public static Connection retrieveConnection() throws SQLException {

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/mydb", "root", "rootroot");
            return connection;
        } catch (SQLException | ClassNotFoundException sqle) {
            System.out.println(">message<" + sqle.getMessage());
        }
        return null;
    }


}
