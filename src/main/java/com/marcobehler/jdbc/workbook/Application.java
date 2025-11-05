package com.marcobehler.jdbc.workbook;

import java.sql.Connection;
import java.sql.DriverManager; import java.sql.SQLException;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Application {
    public static void main(String[] args) throws SQLException {
        try (Connection connection
                     = DriverManager.getConnection("jdbc:h2:~/mydatabase",
                "userName",
                "somePassword"
        )) {
            System.out.println("connection.isValid(0) = " + connection.isValid(0));
        }
        }
    }