package asikOOP.transport.management.system;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class db_connection {

    private db_connection() {}

    // как на фото:
    private static final String url = "jdbc:postgresql://localhost:5432/asik3transport";
    private static final String user = "postgres";
    private static final String password = "123344";

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(url, user, password);
    }

}
