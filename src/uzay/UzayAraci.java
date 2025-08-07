/** 
* Yüksel Çoban  yuksel.coban@ogr.sakarya.edu.tr
* 21.04.2025  
* UzayAraci Sınıfı
*/
package uzay;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;

public class UzayAraci {

	private String uzayAraciAdi;
	private String cikisGezegeni;
	private String varisGezegeni;
	private String cikisTarihi;
	private String hedefeKalanSaat;
	private String durumu;
	private int yolcuSayisi;
	private List<Kisi> kisiler;
	private Gezegen gezegenCikis;
	private Gezegen gezegenVaris;
	private LocalDate hedefeVaracagiTarih;

	// Constructor: Uzay aracı nesnesini başlatır
	public UzayAraci(String uzayAraciAdi, String cikisGezegeni, String varisGezegeni, String cikisTarihi,
			int saatOlarakMesafe) {
		this.uzayAraciAdi = uzayAraciAdi;
		this.cikisGezegeni = cikisGezegeni;
		this.varisGezegeni = varisGezegeni;
		this.cikisTarihi = cikisTarihi;
		this.hedefeKalanSaat = String.valueOf(saatOlarakMesafe); // Saat mesafesi String olarak tutuluyor
		this.durumu = "Bekliyor"; // Başlangıç durumu "Bekliyor"
		this.yolcuSayisi = 0; // Başlangıçta yolcu sayısı 0
		this.kisiler = new ArrayList<>(); // Yolcular listesi başlatılıyor
	}

	// Getter ve Setter metodları:
	public String getAdi() {
		return uzayAraciAdi;
	}

	public String getCikisGezegeni() {
		return cikisGezegeni;
	}

	public String getVarisGezegeni() {
		return varisGezegeni;
	}

	public String getCikisTarihi() {
		return cikisTarihi;
	}

	public String getHedefeKalanSaat() {
		return hedefeKalanSaat;
	}

	public String getDurumu() {
		return durumu;
	}

	public int getYolcuSayisi() {
		return yolcuSayisi;
	}

	public List<Kisi> getKisiler() {
		return kisiler;
	}

	public String getUzayAraciAdi() {
		return uzayAraciAdi;
	}

	public Gezegen getGezegenCikis() {
		return gezegenCikis;
	}

	public Gezegen getGezegenVaris() {
		return gezegenVaris;
	}

	public void setGezegenCikis(Gezegen gezegen) {
		gezegenCikis = gezegen;
	}

	public void setGezegenVaris(Gezegen gezegen) {
		gezegenVaris = gezegen;
	}

	public void setUzayAraciAdi(String uzayAraciAdi) {
		this.uzayAraciAdi = uzayAraciAdi;
	}

	public void setCikisGezegeni(String cikisGezegeni) {
		this.cikisGezegeni = cikisGezegeni;
	}

	public void setVarisGezegeni(String varisGezegeni) {
		this.varisGezegeni = varisGezegeni;
	}

	public void setCikisTarihi(String cikisTarihi) {
		this.cikisTarihi = cikisTarihi;
	}

	public void setHedefeKalanSaat(String hedefeKalanSaat) {
		this.hedefeKalanSaat = hedefeKalanSaat;
	}

	public void setDurumu(String durumu) {
		this.durumu = durumu;
	}

	public void setYolcuSayisi(int yolcuSayisi) {
		this.yolcuSayisi = yolcuSayisi;
	}

	public void setKisiler(List<Kisi> kisiler) {
		this.kisiler = kisiler;
	}

	public void setHedefeVaracagiTarih(LocalDate hedefeVaracagiTarih) {
		this.hedefeVaracagiTarih = hedefeVaracagiTarih;
	}

	// Yolcu eklemek için metot:Uzay araçlarına ekler.
	public void kisiEkle(Kisi kisi) {
		kisiler.add(kisi);
		yolcuSayisi++; // Yolcu sayısını arttırır
	}

	// Yolcuların durumunu kontrol eder:
	public void yolculariKontrolEt() {
		boolean herkesOlmus = true;
		int i = 0;
		for (Kisi kisi : kisiler) {
			if (kisi.getKalanOmur() > 0) {
				i++;
				herkesOlmus = false;
			}
		}
		this.yolcuSayisi = i;
		if (herkesOlmus) {
			durumu = "İMHA"; // Eğer tüm yolcular ölmüşse "İMHA" durumu
			hedefeKalanSaat = "--"; // "İMHA" durumunda hedefeKalanSaat "--" olarak ayarlanır
		}
	}

	// Varış tarihini hesaplar:
	public void varisTarihiHesapEt() {
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("d.M.yyyy");

		// Gezegenlerde bir günün kaç saat oldugunu ve tarihleri alır
		int gunUzunluguSaatVaris = getGezegenVaris().getBirGunSaati();
		int gunUzunluguSaatCikis = getGezegenCikis().getBirGunSaati();
		LocalDate gezegenTarihiVaris = getGezegenVaris().getGezegendekiTarih();
		LocalDate gezegenTarihiCikis = getGezegenCikis().getGezegendekiTarih();

		// Çıkış tarihini LocalDate formatına dönüştürür:
		LocalDate cikisTarihi = LocalDate.parse(getCikisTarihi(), formatter);

		// Bekleme saati hesaplanır (Gezegenin çıkış tarihi ile uyumlu )
		int beklemeSaat = (int) ChronoUnit.DAYS.between(gezegenTarihiCikis, cikisTarihi) * gunUzunluguSaatCikis;
		int hedefeKalanSaatInt = Integer.parseInt(hedefeKalanSaat) + beklemeSaat;

		// Varış tarihi hesaplanır: Varış gezegeninin tarihine hedefeKalanSaat kadar gün
		// eklenir
		this.hedefeVaracagiTarih = gezegenTarihiVaris.plusDays(hedefeKalanSaatInt / gunUzunluguSaatVaris);
	}

	// Hedefe varacağı tarihi döndürmesi için:
	public String getHedefeVaracagiTarih() {
	    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("d.M.yyyy");
	    if (durumu != "İMHA") {
	        if (hedefeVaracagiTarih == null) {
	            varisTarihiHesapEt(); // Hedefe varış tarihi hesaplanmadıysa hesaplar
	        }

	        // Tarihi formatlıyoruz
	        String tarihStr = hedefeVaracagiTarih.format(formatter);
	        String[] tarihParcalari = tarihStr.split("\\.");

	        // Gün ve ayı kontrol edip başlarına 0 ekliyoruz
	        String gun = tarihParcalari[0];
	        String ay = tarihParcalari[1];
	        String yil = tarihParcalari[2];

	        // Gün ve ay tek haneliyse başlarına 0 ekliyoruz
	        gun = gun.length() == 1 ? "0" + gun : gun;
	        ay = ay.length() == 1 ? "0" + ay : ay;

	        // Formatlanmış tarihi geri döndürüyoruz
	        return String.format("%s.%s.%s", gun, ay, yil); 
	    } else {
	        return "--"; // "İMHA" durumunda "--" döner hedefe varacagi tarih
	    }
	}

	public void guncelleDurum(List<Gezegen> gezegenler) {
		yolculariKontrolEt(); // Yolcuların durumunu kontrol et
		if (durumu.equals("İMHA") || durumu.equals("Vardı")) {
			return; // Eğer uzay aracı "İMHA" durumundaysa veya "Vardı" durumundaysa daha fazla
					// işlem yapma
		}

		for (Gezegen gezegen : gezegenler) {
			if (gezegen.getAd().equals(cikisGezegeni)) {
				String gezegenTarihiStr = gezegen.getGezegendekiTarih().format(DateTimeFormatter.ofPattern("d.M.yyyy"));
				if (gezegenTarihiStr.equals(cikisTarihi)) {
					durumu = "Yolda"; // Eğer gezegenin tarihi ile çıkış tarihi uyuşuyorsa "Yolda" durumuna geç
				}
				break;
			}
		}

		// Eğer uzay aracı "Yolda" ise hedefe kalan saat düşürülür
		if (durumu.equals("Yolda")) {
			if (!hedefeKalanSaat.equals("--")) {
				int saat = Integer.parseInt(hedefeKalanSaat);
				saat--; // Saat bir azaltılır araç yoldaysa
				hedefeKalanSaat = String.valueOf(saat);
			}

			// Eğer hedefe kalan saat sıfırsa araç hedefe varmıştır.
			if (Integer.parseInt(hedefeKalanSaat) <= 0) {
				durumu = "Vardı";
				hedefeKalanSaat = "0";
			}
		}
	}
}
