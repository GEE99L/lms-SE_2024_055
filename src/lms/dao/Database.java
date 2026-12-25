package lms.dao;

import lms.exception.DataAccessException;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public final class Database {
    public static final String DEFAULT_URL = "jdbc:sqlite:lms.db";

    private Database() { }

    public static String url() {
        return System.getProperty("lms.db.url", DEFAULT_URL);
    }

    public static Connection getConnection() throws SQLException {
        try {
            Class.forName("org.sqlite.JDBC");
        } catch (ClassNotFoundException e) {
            throw new SQLException("SQLite JDBC driver not found", e);
        }
        Connection con = DriverManager.getConnection(url());
        if (url().startsWith("jdbc:sqlite:")) {
            try (Statement st = con.createStatement()) {
                st.execute("PRAGMA foreign_keys = ON");
            }
        }
        return con;
    }

    public static void init() {
        String[] ddl = {
            "CREATE TABLE IF NOT EXISTS items ("
                + " id VARCHAR(20) PRIMARY KEY,"
                + " type VARCHAR(10) NOT NULL,"
                + " title VARCHAR(200) NOT NULL,"
                + " detail VARCHAR(200) NOT NULL)",
            "CREATE TABLE IF NOT EXISTS members ("
                + " id VARCHAR(20) PRIMARY KEY,"
                + " name VARCHAR(100) NOT NULL,"
                + " type VARCHAR(10) NOT NULL)",
            "CREATE TABLE IF NOT EXISTS loans ("
                + " item_id VARCHAR(20) NOT NULL,"
                + " member_id VARCHAR(20) NOT NULL,"
                + " borrowed_at VARCHAR(30) NOT NULL,"
                + " returned_at VARCHAR(30),"
                + " PRIMARY KEY (item_id, borrowed_at),"
                + " FOREIGN KEY (item_id) REFERENCES items(id),"
                + " FOREIGN KEY (member_id) REFERENCES members(id))"
        };
        try (Connection con = getConnection(); Statement st = con.createStatement()) {
            for (String sql : ddl) {
                st.execute(sql);
            }
        } catch (SQLException e) {
            throw new DataAccessException("Could not create the database tables", e);
        }
    }
}
