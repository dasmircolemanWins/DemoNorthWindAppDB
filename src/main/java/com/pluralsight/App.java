package com.pluralsight;

import java.sql.*;
import java.util.Scanner;

public class App {

    public static void main(String[] args) {

        //did we pass in a username and password
        //if not, the application must die
        if(args.length != 2){
            //display a message to the user
            System.out.println("Application needs two args to run: A username and a password for the db");
            //exit the app due to failure because we dont have a usernamne and password from the command line
            System.exit(1);
        }

        //get the username and password from args[]
        String username = args[0];
        String password = args[1];

        //create a scanner to ask the user some questions from our menu
        Scanner myScanner = new Scanner(System.in);

        try (Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/northwind", username, password)){

            while(true){

                System.out.println("""
                        What do you want to do?
                            1) Display All Products
                            2) Display All Customers
                            0) Exit the dang app
                        """);

                switch (myScanner.nextInt()){
                    case 1:
                        displayAllProducts(connection);
                        break;
                    case 2:
                        displayAllCustomers(connection);
                        break;
                    case 0:
                        System.out.println("Goodbye!");
                        System.exit(0);
                    default:
                        System.out.println("invalid choice");
                }

            }

        }catch(SQLException e){
            System.out.println("Could not connect to DB");
            System.exit(1);
        }

    }

    public static void displayAllProducts(Connection connection){

        //we gots to try to run a query and get the results with a prepared statement
        try(

                //create the prepared statment using the passed in connection
                PreparedStatement preparedStatement = connection.prepareStatement("""
                        SELECT
                            ProductName,
                            UnitPrice,
                            UnitsInStock
                        FROM
                            Products
                        ORDER BY
                            ProductName
                        """
                );

                //get the results from the query
                ResultSet results = preparedStatement.executeQuery();

        ){

            //print the results
            printResults(results);

        }catch (SQLException e){
            System.out.println("Could not get all the products");
            System.exit(1);
        }

    }

    public static void displayAllCustomers(Connection connection){
        //we gots to try to run a query and get the results with a prepared statement
        try(

                //create the prepared statment using the passed in connection
                PreparedStatement preparedStatement = connection.prepareStatement("""
                        SELECT
                            ContactName,
                            CompanyName,
                            City,
                            Country,
                            Phone
                        FROM
                            Customers
                        ORDER BY
                            Country
                        """
                );

                //get the results from the query
                ResultSet results = preparedStatement.executeQuery();

        ){

            //print the results
            printResults(results);

        }catch (SQLException e){
            System.out.println("Could not get all the customers");
            System.exit(1);
        }
    }

    //this method will be used in the displayMethods to actually print the results to the screen
    public static void printResults(ResultSet results) throws SQLException {
        //get the meta data so we have access to the field names
        ResultSetMetaData metaData = results.getMetaData();
        //get the number of rows returned
        int columnCount = metaData.getColumnCount();

        //this is looping over all the results from the DB
        while(results.next()){

            //loop over each column in the rown and display the data
            for (int i = 1; i <= columnCount; i++) {
                //gets the current colum name
                String columnName = metaData.getColumnName(i);
                //get the current column value
                String value = results.getString(i);
                //print out the column name and column value
                System.out.println(columnName + ": " + value + " ");
            }

            //print an empty line to make the results prettier
            System.out.println();

        }

    }

}
//
//package com.pluralsight;
//
//import java.awt.*;
//import java.util.Scanner;
//import java.sql.*;
//
//public class App {
//
//    public static void main(String[] args) {
//
//        //did we pass in a username and password
//        //if not, the application must die
//        if (args.length != 2) {
//            //display a message to the user
//            System.out.println("Application needs two args to run: A username and a password for the db");
//            //exit the app due to failure because we dont have a usernamne and password from the command line
//            System.exit(1);
//        }
//
//        //get the username and password from args[]
//        String username = args[0];
//        String password = args[1];
//
//        //create a scanner to ask the user some questions from our menu
//        Scanner myScanner = new Scanner(System.in);
//
//        try (Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/northwind", username, password)) {
//
//            while (true) {
//
//                System.out.println("""
//                        What do you want to do?
//                            1) Display All Products
//                        """);
//
//                switch (myScanner.nextInt()) {
//                    case 1:
//                        displayAllProducts(connection);
//                        break;
//                }
//            }
//        } catch (SQLException e) {
//            System.out.println("Could not connect to DB");
//            System.exit(1);
//        }
//    }
//    public static void displayAllProducts(Connection connection) {
//
//        try (
//                PreparedStatement preparedStatement = connection.prepareStatement("""
//                SELECT
//                    ProductID,
//                    ProductName,
//                    UnitPrice,
//                    UnitsInStock
//                FROM
//                    Products
//                ORDER BY
//                    ProductID
//            """);
//
//                ResultSet results = preparedStatement.executeQuery();
//        ) {
//
//            printResults(results);
//
//        } catch (SQLException e) {
//            System.out.println("Could not get all the products");
//            System.exit(1);
//        }
//    }
//
//    //this method will be used in the displayMethods to actually print the results to the screen
//    public static void printResults(ResultSet results) throws SQLException {
//
//        System.out.printf("%-5s %-30s %-10s %-10s\n",
//                "ID", "Name", "Price", "Stock");
//        System.out.println("--------------------------------------------------------------");
//
//        while (results.next()) {
//            int id = results.getInt("ProductID");
//            String name = results.getString("ProductName");
//            double price = results.getDouble("UnitPrice");
//            int stock = results.getInt("UnitsInStock");
//
//            System.out.printf("%-5d %-30s %-10.2f %-10d\n",
//                    id, name, price, stock);
//        }
//    }