import java.util.List;
import java.util.Scanner;

import dao.KitapDAO;
import dao.UyeDAO;
import dao.YazarDAO;
import model.Kitap;
import model.Uye;
import model.Yazar;

public class Main {
    public static void main(String[] args) {
        Scanner s= new Scanner(System.in);
        System.out.println("=== Kutuphane Sistemi DAO Testi ===");
        System.out.println("1. Yazar ekle");
        System.out.println("2. Yazar listesi");
        System.out.println("3. Kitap ekle");
        System.out.println("4. Kitap listesi");
        System.out.println("5. Uye ekle");
        System.out.println("6. Uye listesi");
        int x= Integer.parseInt(s.nextLine());
        YazarDAO yazarDAO= new YazarDAO();
        KitapDAO kitapDAO= new KitapDAO();
        UyeDAO uyeDAO= new UyeDAO();

        switch(x){
            case 1:
                //1.Test: Veri tabanına yeni bir yazar ekleme
                System.out.println("Isim girin: ");
                String a= s.nextLine();
                System.out.println("Ulke adi girin: ");
                String u= s.nextLine();
                Yazar yeniYazar= new Yazar(a, u);
                System.out.println("Yeni yazar ekleniyor....");
                yazarDAO.yazarEkle(yeniYazar);

                System.out.println("\n------------------------------\n");
                List <Yazar> yazarlar= yazarDAO.tumYazarlar();
    
                for(Yazar yazar: yazarlar){
                    System.out.println("ID :" + yazar.getId() + " | Isim: " + yazar.getIsim()+ " | Ulke: " + yazar.getUlke());
            }
                break; 
                
            case 2:
                //2. Test Veri tabanındaki yazarları listeleme
                List <Yazar> yazarlr= yazarDAO.tumYazarlar();
    
                for(Yazar yazar: yazarlr){
                System.out.println("ID :" + yazar.getId() + " | Isim: " + yazar.getIsim()+ " | Ulke: " + yazar.getUlke());
                }
                break;

            case 3:
                //3. Test veri tabanına kitap ekleme
                System.out.println("Kitap basligini girin: ");
                String baslik= s.nextLine();
                System.out.println("ISBN girin: ");
                String isbn = s.nextLine();
                System.out.println("Databasedeki yazar id'sini girin: ");
                int yazarID= Integer.parseInt(s.nextLine());
                System.out.println("Yayin yilini girin: ");
                int yayinYili=Integer.parseInt(s.nextLine());
                Kitap kitap = new Kitap(baslik,isbn,yazarID,yayinYili);
                System.out.println("Yeni kitap ekleniyor....");
                kitapDAO.kitapEkle(kitap);
                System.out.println("\n-----------------------------------\n");
                List<Kitap> kitaplar = kitapDAO.tumKitaplar();

                for(Kitap k: kitaplar){
                    System.out.println("ID: " + k.getId() + " | Baslik: " + k.getBaslik() + " | ISBN: " + k.getIsbn() + " | Yazar ID: " + k.getYazarId() + " | Yayin yili: " +k.getYayinYili());
                }
                break;

            case 4:
                //4. Test veri tabanındaki kitapları listeleme
                List<Kitap> kitaplr = kitapDAO.tumKitaplar();

                for(Kitap k: kitaplr){
                    System.out.println("ID: " + k.getId() + " | Baslik: " + k.getBaslik() + " | ISBN: " + k.getIsbn() + " | Yazar ID: " + k.getYazarId() + " | Yayin yili: " +k.getYayinYili());
                }
                break;

            case 5:
                //5.Test veri tabanına üye ekleme
                System.out.println("Kullanici adini girin: ");
                String ka= s.nextLine();
                System.out.println("Eposta adresini girin: ");
                String ep= s.nextLine();
                Uye uye= new Uye(ka,ep);
                System.out.println("Yeni uye ekleniyor....");
                uyeDAO.uyeEkle(uye);

                System.out.println("\n-----------------------------\n");
                List <Uye> uyeler = uyeDAO.tumUyeler();

                for(Uye uu: uyeler){
                    System.out.println("ID: " + uu.getId() + " | Uye adi: " + uu.getAd_soyad() + " | Uye epostasi : " + uu.getEposta() + " | Uyelik Tarihi: " + uu.getKayit_tarihi());
                }
                break;
            case 6:
                //6. Test veri tabanındaki üyeleri listeleme
                   List <Uye> uyelr = uyeDAO.tumUyeler();

                for(Uye uu: uyelr){
                    System.out.println("ID: " + uu.getId() + " | Uye adi: " + uu.getAd_soyad() + " | Uye epostasi : " + uu.getEposta() + " | Uyelik Tarihi: " + uu.getKayit_tarihi());
                }
                break;


            default:
                // Listeden yanlış seçenek girilirse sistem hatası verip uygulamadan çıkma
                System.out.println("Hatali secenek girdiniz. Uygulamayi yeniden baslatin. ");
                break;    
        }
        s.close();
    }
}