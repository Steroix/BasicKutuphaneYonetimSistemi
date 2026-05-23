package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import database.DBConnection;
import model.Yazar;

public class YazarDAO {
    public void yazarEkle(Yazar yazar){
        String sql = "INSERT INTO yazarlar (isim, ulke) VALUES (?,?)";

        try{
            Connection con = DBConnection.getConnection();
            PreparedStatement stmt = con.prepareStatement(sql);
            stmt.setString(1, yazar.getIsim());
            stmt.setString(2, yazar.getUlke());

            int etiketlenenSatir = stmt.executeUpdate();
            if(etiketlenenSatir > 0){
                System.out.println("Yazar basariyla eklendi.");
            }
        } catch (SQLException e) {
            System.out.println("Yazar eklenirken bir sorun olustu.");
            e.printStackTrace();
        }
    }
    public List<Yazar> tumYazarlar(){
        List<Yazar> yazarlar = new ArrayList<>();
        String sql = "SELECT id, isim, ulke FROM Yazarlar";
        try(Connection conn = DBConnection.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery()){
                while(rs.next()){
                    Yazar yazar= new Yazar();
                    yazar.setId(rs.getInt("id"));
                    yazar.setIsim(rs.getString("isim"));
                    yazar.setUlke(rs.getString("ulke"));
                    
                    yazarlar.add(yazar);
                }
            }catch(SQLException e){
                System.out.println("Hata: Yazarlar listelenirken bir hata olustu!");
                e.printStackTrace();
            }
            return yazarlar;

    }
    

}
