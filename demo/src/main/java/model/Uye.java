package model;

import java.sql.Date;

public class Uye {
    private int id;
    private String ad_soyad;
    private String eposta;
    private Date kayit_tarihi;
    
    public Uye(){}

    public Uye(String ad_soyad, String eposta) {
        this.ad_soyad = ad_soyad;
        this.eposta = eposta;
    }

    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public String getAd_soyad() {
        return ad_soyad;
    }
    public void setAd_soyad(String ad_soyad) {
        this.ad_soyad = ad_soyad;
    }
    public String getEposta() {
        return eposta;
    }
    public void setEposta(String eposta) {
        this.eposta = eposta;
    }
    public Date getKayit_tarihi() {
        return kayit_tarihi;
    }
    public void setKayit_tarihi(Date kayit_tarihi) {
        this.kayit_tarihi = kayit_tarihi;
    }
    
}
