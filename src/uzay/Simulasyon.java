/** 
* Yüksel Çoban  yuksel.coban@ogr.sakarya.edu.tr
* 20.04.2025  
* Simulasyon Sınıfı
*/
package uzay;


import java.time.format.DateTimeFormatter;
import java.util.List;

public class Simulasyon {

	// Gezegenler ve Uzay Araçları listeleri
	private static List<Gezegen> gezegenler;
	private static List<UzayAraci> uzayAraclari;

	private static int donguSayisi = 0;

	// Simülasyonu 1 saat ilerleten metod
	public static void ilerle(int saat) {
		for (Gezegen gezegen : gezegenler) {
			gezegen.saatGecir(); // Gezegenlerin zamanı ilerletiliyor
		}

		for (UzayAraci uzayAraci : uzayAraclari) {
			uzayAraci.guncelleDurum(gezegenler); // Uzay aracının durumu güncelleniyor
			uzayAraci.yolculariKontrolEt(); // Uzay aracındaki yolcular kontrol ediliyor

			for (Kisi kisi : uzayAraci.getKisiler()) {
				kisi.saatGecir(); // Yolcuların zamanı ilerletiliyor
			}
		}
	}

	// İsimden gezegen bulma metodu:
	private static Gezegen gezegeninAdi(List<Gezegen> gezegenler, String gezegenAdi) {
		for (Gezegen gezegen : gezegenler) {
			if (gezegen.getAd().equals(gezegenAdi)) {
				return gezegen;
			}
		}
		return null;
	}

	// Ekranı temizleyen metod:
	private static void ekranTemizle() {
		try {
			// Thread.sleep(0);
			System.out.println("\033[H\033[2J"); // temizleme metodu
			System.out.flush();
		} catch (Exception e) {
			System.out.println("Ekran temizlenemedi.");
		}
	}

	public static void main(String[] args) {
		

		// Dosya okuma nesnesi:
		DosyaOkuma dosyaOkuma = new DosyaOkuma();

		// Dosyalardan veriler okunuyor:
		List<Kisi> kisiler = dosyaOkuma.kisilerDosyasiniOku();
		gezegenler = dosyaOkuma.gezegenlerDosyasiniOku();
		uzayAraclari = dosyaOkuma.araclarDosyasiniOku();

		// Kisiler, bulundukları uzay araçlarına ekleme islemi:
		for (Kisi kisi : kisiler) {
			for (UzayAraci uzayAraci : uzayAraclari) {
				if (kisi.getBulunduguUzayAraciAdi().equals(uzayAraci.getAdi())) {
					uzayAraci.kisiEkle(kisi);
				}
			}
		}

		// Uzay araçlarının çıkış ve varış gezegenlerini atama işlemi:
		for (UzayAraci uzayAraci : uzayAraclari) {
			for (Gezegen gezegen : gezegenler) {
				if (uzayAraci.getCikisGezegeni().equals(gezegen.getAd()))
					uzayAraci.setGezegenCikis(gezegen);
				else if (uzayAraci.getVarisGezegeni().equals(gezegen.getAd()))
					uzayAraci.setGezegenVaris(gezegen);
			}
		}

		while (true) {
			

			ekranTemizle(); // Ekranı temizle

			ilerle(1); // 1 saat ilerle

			donguSayisi++;

			// Toplam geçen saati yazdır
			System.out.println("Toplam Geçen Saat: " + donguSayisi + " saat");

			// Her döngüde tüm gezegenlerin nüfusu sıfırlanıyor (yeniden hesaplamak için)
			for (Gezegen gezegen : gezegenler) {
				gezegen.setNufus(0);
			}

			// Uzay araçlarının durumlarına göre gezegenlerin nüfusu güncelleniyor:
			for (UzayAraci uzayAraci : uzayAraclari) {
				String durum = uzayAraci.getDurumu();

				if (durum.equals("Yolda") || durum.equals("İMHA")) {
					continue; // Yoldaki veya imha olmuş araçlar nüfusa eklenmez.
				}

				String gezegenAdi;
				if (durum.equals("Bekliyor")) {
					gezegenAdi = uzayAraci.getCikisGezegeni();
				} else if (durum.equals("Vardı")) {
					gezegenAdi = uzayAraci.getVarisGezegeni();
				} else {
					continue;
				}

				Gezegen hedefGezegen = gezegeninAdi(gezegenler, gezegenAdi);
				if (hedefGezegen != null) {
					hedefGezegen.setNufus(hedefGezegen.getNufus() + uzayAraci.getYolcuSayisi());
				}
			}

			// Gezegenlerin bilgilerini yazdırıyoruz:
			System.out.println("Gezegenler:");
			System.out.print("\t\t");
			for (Gezegen gezegen : gezegenler) {
				System.out.print(String.format(" ---" + gezegen.getAd() + "---\t"));
			}
			System.out.println();

			// Gezegenlerin tarihlerinı yazdırıyoruz:
			System.out.print("Tarih\t\t");
			for (Gezegen gezegen : gezegenler) {
				String tarihStr = gezegen.getGezegendekiTarih().format(DateTimeFormatter.ofPattern("d.M.yyyy"));
				String[] tarihParcalari = tarihStr.split("\\.");
				String gun = tarihParcalari[0];
				String ay = tarihParcalari[1];
				String yil = tarihParcalari[2];

				// Tek haneli aylar için 0 ekliyoruz basına
				ay = ay.length() == 1 ? "0" + ay : ay;

				// Eğer gün tek haneliyse ayla arasına sadece bir boşluk, çift haneliyse iki
				// boşluk bırakıyoruz
				String gunFormatli = gun.length() == 2 ? String.format(" %-2s", gun) : String.format(" %-1s", gun);

				// Tarihi yazdırıyoruz
				System.out.print(String.format("%s.%2s.%4s\t", gunFormatli, ay, yil));
			}

			System.out.println();

			// Gezegenlerin nüfuslarını yazdırıyoruz:
			System.out.print("Nüfus\t\t");
			for (Gezegen gezegen : gezegenler) {
				System.out.print(String.format("    " + gezegen.getNufus() + "\t\t"));
			}
			System.out.println("\n");

			// Uzay araçlarının bilgilerini yazdirıyoruz:
			System.out.println("Uzay Araçları:");
			System.out.printf("%-16s %-12s %-8s %-12s %-29s %-20s\n", "Uzay Aracı Adı", "Durum", "Çıkış", "Varış",
					"Hedefe Kalan Saat", "Hedefe Varacağı Tarih");

			for (UzayAraci uzayAraci : uzayAraclari) {
				System.out.printf("%-16s %-12s %-8s %-12s %-29s %-20s\n", uzayAraci.getAdi(), uzayAraci.getDurumu(),
						uzayAraci.getCikisGezegeni(), uzayAraci.getVarisGezegeni(), uzayAraci.getHedefeKalanSaat(),
						uzayAraci.getHedefeVaracagiTarih());
			}

			// Eğer tüm araçlar "Vardı" veya "İMHA" durumuna geldiyse simülasyon tamamlanmalıydı:
			boolean tumAraclarVardi = true; // Başlangıçta tüm araçların "Vardı" ya da "İMHA" durumunda olduğu varsayılır.

			for (UzayAraci uzayAraci : uzayAraclari) {
			    // Eğer bir araç "Yolda" ise, simülasyon devam etmeli
			    if (uzayAraci.getDurumu().equals("Yolda") || 
				uzayAraci.getDurumu().equals("Bekliyor")) {
			        tumAraclarVardi = false;
			        break; // "Yolda" olan bir araç varsa simülasyon devam eder, döngüden çıkılır
			    }
			}

			// Eğer tüm araçlar "Vardı" veya "İMHA" durumunda ise simülasyonu tamamla
			if (tumAraclarVardi) {
			    System.out.println("SİMÜLASYON TAMAMLANDI");
				System.exit(0);
			}
		}
	}
}
