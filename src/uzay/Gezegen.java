/** 
* Yüksel Çoban  yuksel.coban@ogr.sakarya.edu.tr
* 29.03.2025  
* Gezegen Sınıfı
*/
package uzay;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class Gezegen {

    private String gezegenAdi;
    private int gezegendekiBirGunSaati;
    private LocalDate gezegendekiTarih;  // Artık LocalDate tipi
    private int nufus;
    private int gezegendekiSaat = 0; // başlangıçta 0, 00:00

    // constructor:
    public Gezegen(String gezegenAdi, int gezegendekiBirGunSaati, String gezegendekiTarih) {
        this.gezegenAdi = gezegenAdi;
        this.gezegendekiBirGunSaati = gezegendekiBirGunSaati;
        
        // Dosyadan gelen tarih string'ini LocalDate'e çevirip atıyoruz
        if (gezegendekiTarih == null || gezegendekiTarih.isEmpty()) {
            throw new IllegalArgumentException("Gezegen tarihi boş olamaz");
        }
        this.gezegendekiTarih = LocalDate.parse(gezegendekiTarih, DateTimeFormatter.ofPattern("d.M.yyyy"));
    }

    // setter-getter metodlar:
    public String getAd() {
        return gezegenAdi;
    }

    public void setAd(String gezegenAdi) {
        this.gezegenAdi = gezegenAdi;
    }

    public int getBirGunSaati() {
        return gezegendekiBirGunSaati;
    }

    public void setBirGunSaati(int gezegendekiBirGunSaati) {
        this.gezegendekiBirGunSaati = gezegendekiBirGunSaati;
    }

    public LocalDate getGezegendekiTarih() {
        return gezegendekiTarih;
    }

    public void setGezegendekiTarih(LocalDate gezegendekiTarih) {
        if (gezegendekiTarih == null) {
            throw new IllegalArgumentException("Gezegen tarihi null olamaz");
        }
        this.gezegendekiTarih = gezegendekiTarih;
    }

    public int getNufus() {
        return nufus;
    }

    public void setNufus(int nufus) {
        this.nufus = nufus;
    }
    
    public void addNufus(int nufus) {
    	this.nufus += nufus;
    }

    // Gezegendeki nüfusları güncelledim:
    public void gezegenNufuslariniGuncelle(List<Gezegen> gezegenler, List<UzayAraci> uzayAraclari, List<Kisi> kisiler) {
        // İlk önce tüm gezegenlerin nüfusları 0
        for (Gezegen gezegen : gezegenler) {
            gezegen.setNufus(0);
        }

        // Tüm kişileri kontrol ettim:
        for (Kisi kisi : kisiler) {
            UzayAraci arac = kisi.getBulunduguUzayAraci();

            // Kişi yaşıyorsa ve bir uzay aracında ise
            if (kisi.getKalanOmur() > 0 && arac != null) {
                String cikisGezegeniAd = arac.getCikisGezegeni();

                // Cikis gezegeninin adını kullanarak gezegen nesnesini bul
                Gezegen bulunduguGezegen = null;
                for (Gezegen gezegen : gezegenler) {
                    if (gezegen.getAd().equals(cikisGezegeniAd)) {
                        bulunduguGezegen = gezegen;
                        break;
                    }
                }

                // Eğer bulunduguGezegen null değilse, nüfus artırabiliriz
                if (bulunduguGezegen != null && (arac.getDurumu().equals("Vardı") || arac.getDurumu().equals("Bekliyor"))) {
                    bulunduguGezegen.setNufus(arac.getYolcuSayisi());
                }
            }
        }
    }

    // Gezegendeki saati her döngüde 1 artırıp, tarihi güncelleme işlemi:
    public void saatGecir() {
        gezegendekiSaat++;

        // Eğer saat bir günü tamamladıysa
        if (gezegendekiSaat == gezegendekiBirGunSaati) {
            gezegendekiSaat = 0;

            // O anki tarihi alıp, 1 gün artırıyorum
            gezegendekiTarih = gezegendekiTarih.plusDays(1);
        }
    }
}
