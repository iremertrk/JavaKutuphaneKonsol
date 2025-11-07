import java.util.ArrayList;
import java.util.List;
import java.time.LocalDate;
import java.util.Scanner;

public class Kutuphane {
    private List<Kitap> kitapListesi;
    private List<Uye> uyeListesi;
    private List<OduncIslem> oduncListesi;
    private int islemSayaci = 1;

public Kutuphane() {
    kitapListesi = DosyaIslemleri.kitaplariOku("kitaplar.txt");
    uyeListesi = DosyaIslemleri.uyeleriOku("uyeler.txt");
    oduncListesi = DosyaIslemleri.oduncOku("odunc.txt", kitapListesi, uyeListesi);
}

public void kitapEkle(Kitap k) {
    kitapListesi.add(k);
    System.out.println("Kitap eklendi: " + k.getBilgiler());
}

    public void kitapSil(int kitapId) {
        kitapListesi.removeIf(k -> k.getKitapId() == kitapId);
        System.out.println("Kitap silindi (ID: " + kitapId + ")");
    }

    public void kitapGuncelle(int kitapId, Scanner scanner) {
    Kitap kitap = null;
    for (Kitap k : kitapListesi) {
        if (k.getKitapId() == kitapId) {
            kitap = k;
            break;
        }
    }

    if (kitap == null) {
        System.out.println("Kitap bulunamadı.");
        return;
    }

    System.out.println("Güncellemek istediğiniz alanları seçiniz:");
    System.out.println("1 - Kitap Adı");
    System.out.println("2 - Yazarı");
    System.out.println("3 - Türü");
    System.out.println("4 - Yayın Yılı");
    System.out.println("5 - Adet");
    System.out.println("0 - Çıkış");

    boolean devam = true;
    while (devam) {
        System.out.print("Seçiminiz: ");
        int secim = scanner.nextInt();
        scanner.nextLine(); 

        switch (secim) {
            case 1:
                System.out.print("Kitap adı: ");
                String guncelAd = scanner.nextLine();
                kitap.setAd(guncelAd);
                System.out.println("Kitap adı güncellendi.");
                break;
            case 2:
                System.out.print("Yazarı: ");
                String guncelYazar = scanner.nextLine();
                kitap.setYazar(guncelYazar);
                System.out.println("Yazar güncellendi.");
                break;
            case 3:
                System.out.print("Türü: ");
                String guncelTur = scanner.nextLine();
                kitap.setTur(guncelTur);
                System.out.println("Türü güncellendi.");
                break;
            case 4:
                System.out.print("Yayın Yılı: ");
                int guncelYil = scanner.nextInt();
                scanner.nextLine(); 
                kitap.setYayinYili(guncelYil);
                System.out.println("Yayın yılı güncellendi.");
                break;

            case 5:
                System.out.print("Yeni adet: ");
                int guncelAdet = scanner.nextInt();
                kitap.setAdet(guncelAdet);
                System.out.println("Adet güncellendi.");
                break;
            case 0:
                devam = false;
                break;
            default:
                System.out.println("Geçersiz seçim.");
        }
    }

    System.out.println("Kitap bilgileri başarıyla güncellendi:");
    System.out.println(kitap.getBilgiler());
}


    public void kitaplariListele() {
        System.out.println("Kitaplar:");
        for (Kitap k : kitapListesi) {
            System.out.println(k.getBilgiler());
        }
    }

    public void uyeEkle(Uye u) {
        uyeListesi.add(u);
        System.out.println("Üye eklendi: " + u.getBilgiler());
    }

    public void uyeSil(int uyeId) {
        uyeListesi.removeIf(u -> u.getUyeId() == uyeId);
        System.out.println("Üye silindi (ID: " + uyeId + ")");
    }

    public void uyeGuncelle(int uyeId, Scanner scanner) {
    Uye uye = null;
    for (Uye u : uyeListesi) {
        if (u.getUyeId() == uyeId) {
            uye = u;
            break;
        }
    }

    if (uye == null) {
        System.out.println("Üye bulunamadı.");
        return;
    }

    System.out.println("Güncellemek istediğiniz alanları seçiniz:");
    System.out.println("1 - Ad Soyad");
    System.out.println("2 - E-Posta");
    System.out.println("0 - Çıkış");

    boolean devam = true;
    while (devam) {
        System.out.print("Seçiminiz: ");
        int secim = scanner.nextInt();
        scanner.nextLine();

        switch (secim) {
            case 1:
                System.out.print("Yeni Ad Soyad: ");
                String guncelAdSoyad = scanner.nextLine();
                uye.setAdSoyad(guncelAdSoyad);
                System.out.println("Ad Soyad güncellendi.");
                break;
            case 2:
                System.out.print("Yeni E-Posta: ");
                String guncelEposta = scanner.nextLine();
                uye.setEposta(guncelEposta);
                System.out.println("E-Posta güncellendi.");
                break;
            case 0:
                devam = false;
                break;
            default:
                System.out.println("Geçersiz seçim.");
        }
    }

    System.out.println("Üye bilgileri başarıyla güncellendi:");
    System.out.println(uye.getBilgiler());
}


    public void uyeleriListele() {
        System.out.println("Üyeler:");
        for (Uye u : uyeListesi) {
            System.out.println(u.getBilgiler());
        }
    }

    public void kitapOduncVer(int kitapId, int uyeId) {
        Kitap kitap = null;
        Uye uye = null;

        for (Kitap k : kitapListesi) {
            if (k.getKitapId() == kitapId) {
                kitap = k;
                break;
            }
        }

        for (Uye u : uyeListesi) {
            if (u.getUyeId() == uyeId) {
                uye = u;
                break;
            }
        }

        if (kitap != null && uye != null && kitap.getAdet() > 0) {
            kitap.setAdet(kitap.getAdet() - 1);
            OduncIslem islem = new OduncIslem(islemSayaci++, kitap, uye, LocalDate.now(), LocalDate.now().plusDays(15));
            oduncListesi.add(islem);
            System.out.println("Kitap ödünç verildi:\n" + islem.islemBilgisi());
        } else {
            System.out.println("Ödünç verilemedi. Kitap bulunamadı, üye bulunamadı veya stok yetersiz.");
        }
    }

    public void kitapIadeAl(int islemId) {
        for (OduncIslem islem : oduncListesi) {
            if (islem.getIslemId() == islemId && !islem.isIadeEdildiMi()) {
                islem.kitapIadeEt();
                Kitap kitap = islem.getKitap();
                kitap.setAdet(kitap.getAdet() + 1);
                System.out.println("Kitap iade alındı: " + islem.getKitap().getAd());
                return;
            }
        }
        System.out.println("İşlem bulunamadı veya kitap zaten iade edilmiş.");
    }

    public void oduncIslemleriniGoster() {
        System.out.println("Ödünç İşlemleri:");
        for (OduncIslem islem : oduncListesi) {
            System.out.println(islem.islemBilgisi());
        }
    }

    public void stokGuncelle(int kitapId, int yeniAdet) {
    for (Kitap kitap : kitapListesi) {
        if (kitap.getKitapId() == kitapId) {
            kitap.setAdet(yeniAdet);
            System.out.println("Stok güncellendi: " + kitap.getAd() + " - Yeni Adet: " + yeniAdet);
            return;
        }
    }
    System.out.println("Kitap bulunamadı.");
}


public List<Kitap> getKitapListesi() {
    return kitapListesi;
}

public List<Uye> getUyeListesi() {
    return uyeListesi;
}

public List<OduncIslem> getOduncListesi() {
    return oduncListesi;
}
}
