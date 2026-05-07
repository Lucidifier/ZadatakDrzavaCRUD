import com.microsoft.sqlserver.jdbc.SQLServerDataSource;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class Drzava {
    public static void  main(String...args) {
        DataSource ds = createDS();
        try(Connection connection = ds.getConnection()) {
            System.out.println("Spajanje na bazu uspjesno");
            Statement stmt = connection.createStatement();
            Scanner sc = new Scanner(System.in);
            int i;
            do{
                System.out.print("Izbornik: \n  1.Unesi novu drzavu \n  2.Izmjeni postojecu drzavu \n  3.Obrisi drzavu \n  4.Prikaz drzave \n  0.Kraj \n");

                String vrijednostUnosa  = sc.nextLine();
                i = Integer.parseInt(vrijednostUnosa);
                if(i==1) {
                    System.out.println("Unesi naziv drzave koju zelis unijeti");
                    String drzavaNaziv = sc.nextLine();
                    int rowsAffected = stmt.executeUpdate("INSERT INTO Drzava (Naziv) VALUES ('"+drzavaNaziv+"')");
                    System.out.println("Drzava uspjesno unesena");
                }else if(i==2) {
                    System.out.println("Unesi ID drzave koju zelis izmjeniti");
                    String drzavaId = sc.nextLine();
                    int drzavaIdInt = Integer.parseInt(drzavaId);
                    System.out.println("Unesi novi naziv");
                    String drzavaNaziv = sc.nextLine();
                    int rowsAffected = stmt.executeUpdate("UPDATE Drzava SET Naziv = ('"+drzavaNaziv+"') WHERE IDDrzava = "+drzavaIdInt);
                    System.out.println("Drzava uspjesno promjenjena");
                }else if (i==3) {
                    System.out.println("Unesi ID drzave koju zelis obrisati");
                    String drzavaId = sc.nextLine();
                    int drzavaIdInt = Integer.parseInt(drzavaId);
                    int rowsAffected = stmt.executeUpdate("DELETE FROM Drzava WHERE IDDrzava =" + drzavaIdInt);
                    System.out.println("Drzava uspjesno obrisana");

                } else if (i==4) {
                    ResultSet rs = stmt.executeQuery("SELECT IDDrzava, Naziv FROM Drzava");
                    while (rs.next()) {
                        //System.out.printf("%d %s\n", rs.getInt("IDDrzava"), rs.getString("Naziv"));
                        int id = rs.getInt("IDDrzava");
                        String naziv = rs.getString("Naziv");
                        System.out.println(id  + " " + naziv);
                    }
                    rs.close();
                }else {
                    i=0;}
            }while (i!= 0);
            sc.close();
            stmt.close();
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


