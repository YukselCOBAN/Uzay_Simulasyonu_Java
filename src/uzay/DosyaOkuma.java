/** 
* Yüksel Çoban  yuksel.coban@ogr.sakarya.edu.tr
* 29.03.2025  
* DosyaOkuma Sınıfı
*/
package uzay;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class DosyaOkuma {

	// Kişilerin bilgilerini okuma ve bir listeye ekleme:
	public List<Kisi> kisilerDosyasiniOku() {
		List<Kisi> kisilerListesi = new ArrayList<>();
		List<UzayAraci> araclarListesi = araclarDosyasiniOku(); // Araçları önce okudum, sonra kişilerle eşleştirdim

		try (BufferedReader bufrKisiler = new BufferedReader(new FileReader("Kisiler.txt"))) {
			String veri;
			while ((veri = bufrKisiler.readLine()) != null) {
				// Veriyi '#' karakteri ile ayırarak kişilerin bilgilerini aldık.
				String[] kisilerBilgisi = veri.split("#");

				// Eğer verinin formatı hatalıysa, o satırı atlamak için:
				if (kisilerBilgisi.length != 4) {
					System.out.println("Kişi verisi yanlış formatta: " + veri);
					continue;
				}

				// Veriyi ayırarak aldım değişkenlere:
				String isim = kisilerBilgisi[0];
				int yas = Integer.parseInt(kisilerBilgisi[1]);
				int kalanOmur = Integer.parseInt(kisilerBilgisi[2]);
				String uzayAraciAdi = kisilerBilgisi[3];

				UzayAraci uzayAraci = null; // uzay aracı bulma islemi
				for (UzayAraci arac : araclarListesi) {
					if (arac.getAdi().equals(uzayAraciAdi)) {
						uzayAraci = arac;
						break;
					}
				}

				// Eğer aracı bulamazsam, hatayı yazdırıp bu kişiyi atlıyorum
				if (uzayAraci == null) {
					System.out.println("Uzay aracı bulunamadı: " + uzayAraciAdi);
					continue;
				}

				// Kişiyi oluşturup listeye ekleme:
				Kisi kisi = new Kisi(isim, yas, kalanOmur, uzayAraciAdi, uzayAraci);
				kisilerListesi.add(kisi);
			}
		} catch (IOException e1) {
			System.out.println("Kisiler.txt dosyasını okuma hatası: " + e1.getMessage());
		}

		return kisilerListesi; // Sonunda kişilerin listesini döndürdük.
	}

	// Gezegenlerin bilgilerini okuyup listeye ekleme:
	public List<Gezegen> gezegenlerDosyasiniOku() {
		List<Gezegen> gezegenlerListesi = new ArrayList<>();

		try (BufferedReader bufrGezegenler = new BufferedReader(new FileReader("Gezegenler.txt"))) {
			String veri;
			while ((veri = bufrGezegenler.readLine()) != null) {
				// Veriyi '#' karakteri ile ayırarak gezegenlerin bilgilerini aldık
				String[] gezegenlerBilgisi = veri.split("#");

				// Eğer verinin formatı hatalıysa, o satır atlanır:
				if (gezegenlerBilgisi.length != 3) {
					System.out.println("Gezegen verisi yanlış formatta: " + veri);
					continue;
				}

				// Veriyi ayırarak almak:
				String gezegenAdi = gezegenlerBilgisi[0];
				int gunSaati = Integer.parseInt(gezegenlerBilgisi[1]);
				String gezegendekiTarih = gezegenlerBilgisi[2];

				// Gezegen nesnesini oluşturup listeye ekliyorum
				Gezegen gezegen = new Gezegen(gezegenAdi, gunSaati, gezegendekiTarih);
				gezegenlerListesi.add(gezegen);
			}
		} catch (IOException e1) {
			System.out.println("Gezegenler.txt dosyasını okuma hatası: " + e1.getMessage());
		}

		return gezegenlerListesi; // Gezegenlerin listesini döndürur.
	}

	// Uzay araçlarının bilgilerini okuyup bir listeye ekleme işlemi:
	public List<UzayAraci> araclarDosyasiniOku() {
		List<UzayAraci> araclarListesi = new ArrayList<>();

		try (BufferedReader bufrAraclar = new BufferedReader(new FileReader("Araclar.txt"))) {
			String veri;
			while ((veri = bufrAraclar.readLine()) != null) {
				// Veriyi '#' ile ayırarak araçların bilgilerini çıkarm
				String[] araclarinBilgisi = veri.split("#");

				// Eğer format yanlışsa, bu satırı atla
				if (araclarinBilgisi.length != 5) {
					System.out.println("Araç verisi yanlış formatta: " + veri);
					continue;
				}

				// Veriyi ayırarak her bir bilgiyi aldmak için:
				String aracAdi = araclarinBilgisi[0];
				String cikisGezegeni = araclarinBilgisi[1];
				String varisGezegeni = araclarinBilgisi[2];
				String cikisTarihi = araclarinBilgisi[3];
				int saatOlarakMesafe = Integer.parseInt(araclarinBilgisi[4]);

				// Uzay aracını oluşturup listeye ekledik:
				UzayAraci arac = new UzayAraci(aracAdi, cikisGezegeni, varisGezegeni, cikisTarihi, saatOlarakMesafe);
				araclarListesi.add(arac);
			}
		} catch (IOException e1) {
			System.out.println("Araclar.txt dosyasını okuma hatası: " + e1.getMessage());
		}

		return araclarListesi; // Uzay araçlarının listesini döndürüyorum
	}
}
