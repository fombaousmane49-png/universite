package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBconnection {
	private Connection connection;
	private static final String URL = "jdbc:mysql://localhost:3306/universite";
	private static final String USERNAME = "root";
	private static final String PASSWORD = "76413260";
	private static volatile DBconnection instance;

	private DBconnection() throws SQLException {
		this.connection = DriverManager.getConnection(URL, USERNAME, PASSWORD);
	}

	private static DBconnection getInstance() throws SQLException {
		if (instance == null) {
			synchronized (DBconnection.class) {
				if (instance == null) {
					instance = new DBconnection();
				}
			}
		}
		return instance;
	}

	public static Connection getConnection() throws SQLException {
        return getInstance().connection;
    }
    public Connection getConnexionObjet() {
        return connection;
    }
    public void setConnection(Connection connection) {
        this.connection = connection;
    }
}

