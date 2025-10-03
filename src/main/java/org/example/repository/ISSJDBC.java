package org.example.repository;

import gov.nasa.worldwind.geom.Position;
import org.example.utils.JDBCManager;


import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class ISSJDBC {

   // Position position = new Position();
    int updatedFlag = 0;
    boolean deleteFlag = false;
    int insertedFlag = 0;
    public int selectPosition(String longitude, String latitude) {
        try {
            Connection conn = JDBCManager.retrieveConnection();
            Statement statement = conn.createStatement();
            final ResultSet resultSet = statement.executeQuery("SELECT * FROM iss_test WHERE longitudine = '" +
                    longitude + "'" + " AND latitude = '" + latitude + "'");
//            while (resultSet.next()) {
//                System.out.println("Position " + resultSet.getInt(1));
//
//                position.setLatitudine(resultSet.getString(2));
//                position.setLongitudine(resultSet.getString(3));
//            }

            resultSet.close();
            statement.close();
            conn.close();
            return 0;
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        return 0;
    }



    public int insertPosition(String longitude, String latitude) {
        try {
            Connection conn = JDBCManager.retrieveConnection();
            Statement statement = conn.createStatement();

            final int insertedFlag = statement.executeUpdate("INSERT INTO iss_test" +
                    " (longitudine, latitude) VALUES ('" + longitude + "'" + ", '" +  latitude + "')");

            statement.close();
            conn.close();

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        return insertedFlag;
    }

}
