/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

/**
 *
 * @author DELL
 */
public class MySQL {
    
    // creat database connection
    private static Connection connection;
 
    //create statick block for connection
    static { 
        try {
             java.lang.Class.forName("com.mysql.cj.jdbc.Driver");
            connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/adyapana_istitute", "root", "Smali@336#Pradeepa916$420");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    //execute queries
    public static ResultSet execute(String query) throws Exception {

        Statement statement = connection.createStatement();

        if (query.startsWith("SELECT")) { //search
            return statement.executeQuery(query);

        } else {//insert,update,delete
            int result= statement.executeUpdate(query);
            return null;
        }
    }
}
