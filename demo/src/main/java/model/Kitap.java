package model;

public class Kitap {
    private int id;
    private String baslik;
    private String isbn;
    private int yazarId;
    private int yayinYili;

    public Kitap(){}

    public Kitap(String baslik, String isbn, int yazarId, int yayinYili) {
        this.baslik = baslik;
        this.isbn = isbn;
        this.yazarId = yazarId;
        this.yayinYili = yayinYili;
    }

    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public String getBaslik() {
        return baslik;
    }
    public void setBaslik(String baslik) {
        this.baslik = baslik;
    }
    public String getIsbn() {
        return isbn;
    }
    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }
    public int getYazarId() {
        return yazarId;
    }
    public void setYazarId(int yazarId) {
        this.yazarId = yazarId;
    }
    public int getYayinYili() {
        return yayinYili;
    }
    public void setYayinYili(int yayinYili) {
        this.yayinYili = yayinYili;
    }

}
