package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import database.DBConnection;
import model.Kitap;

public class KitapDAO {
    public void kitapEkle(Kitap kitap){
        String sql = "INSERT INTO Kitaplar (baslik, isbn, yazar_id, yayin_yili) VALUES (?,?,?,?)";
        try {
            Connection conn = DBConnection.getConnection();
            PreparedStatement ps= conn.prepareStatement(sql);
            ps.setString(1, kitap.getBaslik());
            ps.setString(2, kitap.getIsbn());
            ps.setInt(3,kitap.getYazarId());
            ps.setInt(4,kitap.getYayinYili());

            int etiketlenenSatir= ps.executeUpdate();
            if(etiketlenenSatir>0){
                System.out.println("Kitap basariyla eklendi.");
            }
        } catch (SQLException e) {
            System.out.println("Kitap eklenirken bir sorun olustu.");
            e.printStackTrace();
        }
    }
    public List<Kitap> tumKitaplar(){
        List <Kitap> kitaplar= new ArrayList<>();
        String sql= "SELECT id, baslik, isbn, yazar_id, yayin_yili FROM Kitaplar";
        try(Connection conn= DBConnection.getConnection();
            PreparedStatement ps= conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery()){
                while(rs.next()){
                    Kitap kitap= new Kitap();
                    kitap.setId(rs.getInt("id"));;
                    kitap.setBaslik(rs.getString("baslik"));
                    kitap.setIsbn(rs.getString("isbn"));
                    kitap.setYayinYili(rs.getInt("yayin_yili"));
                    kitap.setYazarId(rs.getInt("yazar_id"));

                    kitaplar.add(kitap);
                }
            }catch(SQLException e){
                System.out.println("Kitaplar listelenirken bir sorun olustu.");
                e.printStackTrace();
            }
            return kitaplar;
    }
}
