package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import database.DBConnection;
import model.Uye;

public class UyeDAO {
    public void uyeEkle(Uye uye){
        String sql = "INSERT INTO Uyeler (ad_soyad, eposta) VALUES (?,?)";
        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement stmt = con.prepareStatement(sql);
            stmt.setString(1, uye.getAd_soyad());
            stmt.setString(2, uye.getEposta());

            int etiketlenenSatir = stmt.executeUpdate();
            if(etiketlenenSatir>0){
                System.out.println("Yeni uye basariyla eklendi.");
            }
        } catch (SQLException e) {
            System.out.println("Yeni uye eklenirken bir sorun olustu.");
            e.printStackTrace();
        }
    }
    public List<Uye> tumUyeler(){
        List <Uye> uyeler= new ArrayList<>();
        String sql= "SELECT id, ad_soyad, eposta, kayit_tarihi FROM Uyeler";
        try(Connection conn = DBConnection.getConnection(); 
            PreparedStatement stmt= conn.prepareStatement(sql); 
            ResultSet rs = stmt.executeQuery()){
            while(rs.next()){
                Uye uye = new Uye();
                uye.setId(rs.getInt("id"));
                uye.setAd_soyad(rs.getString("ad_soyad"));
                uye.setEposta(rs.getString("eposta"));
                uye.setKayit_tarihi(rs.getDate("kayit_tarihi"));

                uyeler.add(uye);
            }
        }catch(SQLException e){
            System.out.println("Hata: Uyeler listelenirken bir hata olustu!");
            e.printStackTrace();
        }
        return uyeler;
    }

}
