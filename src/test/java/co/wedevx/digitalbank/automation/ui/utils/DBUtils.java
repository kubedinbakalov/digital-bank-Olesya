package co.wedevx.digitalbank.automation.ui.utils;

import java.sql.*;
import java.util.*;

import static co.wedevx.digitalbank.automation.ui.utils.ConfigReader.getPropertiesValue;

public class DBUtils {

    private static Connection connection = null;
    private static Statement statement = null;
    private static ResultSet resultSet = null;

    // Establish connection
    public static void establishConnection() {


        try {
            // NEW driver class — correct for MySQL 8+
            Class.forName("com.mysql.cj.jdbc.Driver");

            connection = DriverManager.getConnection(
                    getPropertiesValue("digitalbank.db.url"),
                    getPropertiesValue("digitalbank.db.username"),
                    getPropertiesValue("digitalbank.db.password"));

        } catch (ClassNotFoundException | SQLException e) {
            e.printStackTrace();
        }
    }

    // SELECT query
    public static List<Map<String, Object>> runSQLSelectQuery(String sqlQuery) throws SQLException {

        if (connection == null) {
            throw new SQLException("Connection is not established. Call establishConnection() first.");
        }

        List<Map<String, Object>> dbResultList = new ArrayList<>();

        try {
            statement = connection.createStatement();
            resultSet = statement.executeQuery(sqlQuery);

            ResultSetMetaData meta = resultSet.getMetaData();
            int columnCount = meta.getColumnCount();

            while (resultSet.next()) {
                Map<String, Object> rowMap = new LinkedHashMap<>();
                for (int col = 1; col <= columnCount; col++) {
                    rowMap.put(meta.getColumnName(col), resultSet.getObject(col));
                }
                dbResultList.add(rowMap);
            }

        } catch (SQLException throwables) {
            throwables.printStackTrace();
        }

        return dbResultList;
    }

    // UPDATE/INSERT/DELETE query
    public static int runSQLUpdateQuery(String sqlQuery) throws SQLException {

        if (connection == null) {
            throw new SQLException("Connection is not established.");
        }

        int rowsAffected = 0;
        try {
            statement = connection.createStatement();
            rowsAffected = statement.executeUpdate(sqlQuery);
        } catch (SQLException throwables) {
            throwables.printStackTrace();
        }
        return rowsAffected;
    }

    // Close resources
    public static void closeConnection() {
        try {
            if (resultSet != null) resultSet.close();
            if (statement != null) statement.close();
            if (connection != null) connection.close();

        } catch (SQLException throwables) {
            throwables.printStackTrace();
        }
    }
}


