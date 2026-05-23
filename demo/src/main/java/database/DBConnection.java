package database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection{
    private static final String URL="jdbc:sqlserver://localhost;instanceName=SQLEXPRESS;databaseName=KutuphaneYonetimSistemi;encrypt=true;trustServerCertificate=true;";
    private static final String USERNAME="sa";
    private static final String PASSWORD="123456";

    private static Connection connection=null;

        public static Connection getConnection(){
            try{
                if(connection == null || connection.isClosed()){
                    Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
                    connection= DriverManager.getConnection(URL,USERNAME,PASSWORD);
                    System.out.println("Veritabanina baglanildi.");
                }
            }catch (ClassNotFoundException e){
                System.out.println("Sürücü bulunamadi.");
                e.printStackTrace();
            }catch (SQLException e){
                System.out.println("Veritabani baglantisi hatasi.");
                e.printStackTrace();
            }
            return connection;
        }
        public static void closeConnection(){
            try{
                if(connection != null && !connection.isClosed()){
                    connection.close();
                    System.out.println("Veritabani baglantisi kapatildi.");
                }
            }catch (SQLException e){
                System.out.println("Veritabani baglantisi kapatilamadi.");
                e.printStackTrace();
            }
        }

}