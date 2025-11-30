package com.core.StepDefinitions.helper;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnect {

    //DB Connection Details for NEWGEN_SIT

    private static final String URL = "jdbc:oracle:thin:@//newgensit.com:1523/sit";
    private static final String USER = "NEW_GEN_USER";
    private static final String PASSWORD = "NEW_GEN_USER_PASSWORD";


    //Load Oracle JDBC driver
    static {

        try{
            Class.forName("oracle.jdbc.driver.OracleDriver");

        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
    }

    //Method to get NEWGEN_SIT DB Connection

    public static Connection getConnection(){

        Connection con = null;

        try{

            con= DriverManager.getConnection(URL,USER,PASSWORD);

            if(con != null){

                System.out.println("NEWGEN_SIT DB Connection Established!");
            }else {

                System.out.println("NEWGEN_SIT DB Connection Failed: Check output console");

            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return con;
    }



}
