package model;

public class Yazar {
    private int id;
    private String isim;
    private String ulke;

    public Yazar(){}

    public Yazar(String isim, String ulke) {
        this.isim = isim;
        this.ulke = ulke;
    }

    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public String getIsim() {
        return isim;
    }
    public void setIsim(String isim) {
        this.isim = isim;
    }
    public String getUlke() {
        return ulke;
    }
    public void setUlke(String ulke) {
        this.ulke = ulke;
    }
    
}
