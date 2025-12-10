package DAO;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

         public class ConnectionDAO {
	
        	 private static final String URL = "jdbc:mysql://localhost:3306/garage_db?useSSL=false&serverTimezone=UTC";
        	    private static final String USER = "root";
        	    private static final String PASSWORD = "";

        	    static {
        	        try {
        	            Class.forName("com.mysql.cj.jdbc.Driver"); 
        	        } catch (ClassNotFoundException e) {
        	            e.printStackTrace();
        	        }
        	    }

        	    public static Connection getConnexion() throws SQLException {
        	        return DriverManager.getConnection(URL, USER, PASSWORD); 
        	    }
      	    
}
