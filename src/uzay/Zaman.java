/** 
* Yüksel Çoban  yuksel.coban@ogr.sakarya.edu.tr
* 30.03.2025  
* Zaman Sınıfı
*/
package uzay;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Zaman {
    
    private int simdikiSaat;
    private LocalDate simdikiTarih; // LocalDate olarak tanımlandı
    private int birGunSaati;
    private String gezegenAdi;

    // Constructor: Başlangıçta saat, tarih, gezegen adı, vb. ayarlandı
    public Zaman(Gezegen gezegen) {
        this.simdikiSaat = 0; // Başlangıçta saat 0 olarak ayarlandı her gezegende 00.00
        this.simdikiTarih = gezegen.getGezegendekiTarih(); // LocalDate tipi döndürülüyorsa sadece atama
        this.birGunSaati = gezegen.getBirGunSaati();
        this.gezegenAdi = gezegen.getAd();
    }

    // Getter ve setter metodları
    public int getSimdikiSaat() {
        return simdikiSaat;
    }

    public String getSimdikiTarih() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("d.M.yyyy");
        return simdikiTarih.format(formatter); // LocalDate'yi string formatına çeviriyoruz
    }

    public int getBirGunSaati() {
        return birGunSaati;
    }

    public String getGezegenAdi() {
        return gezegenAdi;
    }

    public void setSimdikiSaat(int simdikiSaat) {
        this.simdikiSaat = simdikiSaat;
    }

    public void setSimdikiTarih(String simdikiTarih) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("d.M.yyyy");
        this.simdikiTarih = LocalDate.parse(simdikiTarih, formatter); // String'i LocalDate'e çeviriyoruz
    }

    public void setBirGunSaati(int birGunSaati) {
        this.birGunSaati = birGunSaati;
    }

    public void setGezegenAdi(String gezegenAdi) {
        this.gezegenAdi = gezegenAdi;
    }

    // Zamanı 1 saat ileri al
    public void saatGecir() {
        simdikiSaat++; // Saat bir arttırılır
        if (simdikiSaat >= birGunSaati) {
            simdikiSaat = 0; // Saat 24'ü geçerse 0'a döner
            simdikiTarih = simdikiTarih.plusDays(1); // Bir gün ilerletilir
        }
    }
}
