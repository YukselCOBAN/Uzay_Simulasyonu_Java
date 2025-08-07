package uzay;
/** 
* Yüksel Çoban  yuksel.coban@ogr.sakarya.edu.tr
* 30.03.2025  
* Kisi Sınıfı
*/
public class Kisi {

	private String isim;
	private int yas;
	private int kalanOmur; // Saat cinsinden
	private String bulunduguUzayAraciAdi;
	public boolean yasiyor;
	private UzayAraci bulunanUzayAraci;

	// Kişiyi oluşturuyorum, temel bilgilerini veriyorum
	public Kisi(String isim, int yas, int kalanOmur, String bulunduguUzayAraciAdi, UzayAraci bulunanUzayAraci) {
		this.isim = isim;
		this.yas = yas;
		this.kalanOmur = kalanOmur;
		this.bulunduguUzayAraciAdi = bulunduguUzayAraciAdi;
		this.bulunanUzayAraci = bulunanUzayAraci;
		this.yasiyor = true; // Başlangıçta kişi yaşıyor
	}

	// getter-setter metodlar:
	public String getIsim() {
		return isim;
	}

	public void setIsim(String isim) {
		this.isim = isim;
	}

	public int getYas() {
		return yas;
	}

	public void setYas(int yas) {
		this.yas = yas;
	}

	public int getKalanOmur() {
		return kalanOmur;
	}

	public void setKalanOmur(int kalanOmur) {
		this.kalanOmur = kalanOmur;
	}

	public String getBulunduguUzayAraciAdi() {
		return bulunduguUzayAraciAdi;
	}

	public void setBulunduguUzayAraciAdi(String bulunduguUzayAraciAdi) {
		this.bulunduguUzayAraciAdi = bulunduguUzayAraciAdi;
	}

	public UzayAraci getBulunduguUzayAraci() {
		// Burada uzay aracının referansını döndürüyorum
		return bulunanUzayAraci; // bulunanUzayAraci, kişiye ait uzay aracının referansıdır
	}

	// Zaman geçtiğinde kişiyi kontrol ediyorum, eğer ölmediyse kalan ömrünü 1
	// azaltıyorum
	public void saatGecir() {
		if (yasiyor && kalanOmur > 0) {
			kalanOmur--; // Kalan ömrü bir azaltıyorum
			if (kalanOmur <= 0) {
				yasiyor = false; // Kişi öldü, artık yaşamıyor
				bulunanUzayAraci = null; // Kişi öldü, artık bir uzay aracına bağlı değil
			}
		}
	}

}
