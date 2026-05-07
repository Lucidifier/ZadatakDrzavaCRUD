import com.microsoft.sqlserver.jdbc.SQLServerDataSource;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.SQLException;

public class Drzava {
    public static void  main(String...args) {
        DataSource ds = createDS();
        try(Connection connection = ds.getConnection()) {
            System.out.println("Spajanje na bazu uspjesno");
        }catch(SQLException e) {
            System.err.print("Greska u uspostavljanju konekcije");
            e.printStackTrace();
        }
    }

    private static DataSource createDS() {
        SQLServerDataSource ds = new SQLServerDataSource();
        ds.setServerName("localhost");
        ds.setPortNumber(54517);
        ds.setDatabaseName("AdventureWorksOBP");
        ds.setUser("sa");
        ds.setPassword("SQL");
        ds.setEncrypt(false);
        return ds;
    }
}


