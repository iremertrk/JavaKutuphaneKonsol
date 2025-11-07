import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class DosyaIslemleri {

public static void kitaplariYaz(List<Kitap> kitaplar, String dosyaAdi) {
    try (BufferedWriter yazici = new BufferedWriter(new FileWriter(dosyaAdi))) {
        for (Kitap k : kitaplar) {
            yazici.write(k.getKitapId() + "," + k.getAd() + "," + k.getYazar() + "," + k.getTur() + "," + k.getYayinYili() + "," + k.getAdet());
            yazici.newLine();
        }
    } catch (IOException e) {
        System.out.println("Kitapları yazarken hata oluştu: " + e.getMessage());
    }
}



    public static List<Kitap> kitaplariOku(String dosyaAdi) {
        List<Kitap> kitaplar = new ArrayList<>();
        try (BufferedReader okuyucu = new BufferedReader(new FileReader(dosyaAdi))) {
            String satir;
            while ((satir = okuyucu.readLine()) != null) {
                String[] parcalar = satir.split(",");
                Kitap k = new Kitap(
                        Integer.parseInt(parcalar[0]),
                        parcalar[1],
                        parcalar[2],
                        parcalar[3],    
                        Integer.parseInt(parcalar[4]),
                        Integer.parseInt(parcalar[5])
                );
                kitaplar.add(k);
            }
        } catch (IOException e) {
            System.out.println("Kitapları okurken hata oluştu: " + e.getMessage());
        }
        return kitaplar;
    }

    public static void uyeleriYaz(List<Uye> uyeler, String dosyaAdi) {
        try (BufferedWriter yazici = new BufferedWriter(new FileWriter(dosyaAdi))) {
            for (Uye u : uyeler) {
                yazici.write(u.getUyeId() + "," + u.getAdSoyad() + "," + u.getEposta());
                yazici.newLine();
            }
        } catch (IOException e) {
            System.out.println("Üyeleri yazarken hata oluştu: " + e.getMessage());
        }
    }

    public static List<Uye> uyeleriOku(String dosyaAdi) {
        List<Uye> uyeler = new ArrayList<>();
        try (BufferedReader okuyucu = new BufferedReader(new FileReader(dosyaAdi))) {
            String satir;
            while ((satir = okuyucu.readLine()) != null) {
                String[] parcalar = satir.split(",");
                Uye u = new Uye(
                        Integer.parseInt(parcalar[0]),
                        parcalar[1],
                        parcalar[2]
                );
                uyeler.add(u);
            }
        } catch (IOException e) {
            System.out.println("Üyeleri okurken hata oluştu: " + e.getMessage());
        }
        return uyeler;
    }

    public static void oduncYaz(List<OduncIslem> islemler, String dosyaAdi) {
        try (BufferedWriter yazici = new BufferedWriter(new FileWriter(dosyaAdi))) {
            for (OduncIslem o : islemler) {
                yazici.write(o.getIslemId() + "," +
                    "Kitap ID:" + o.getKitap().getKitapId() + "," +
                    "Üye ID:" + o.getUye().getUyeId() + "," +
                    "Ödünç Tarihi: " + o.getOduncTarihi() + "," +
                    "İade Tarihi: " + o.getIadeTarihi() + "," +
                    "İade Edildi Mi? : " + o.isIadeEdildiMi());
                yazici.newLine();
            }
        } catch (IOException e) {
            System.out.println("Ödünç işlemleri yazılamadı: " + e.getMessage());
        }
    }

public static List<OduncIslem> oduncOku(String dosyaAdi, List<Kitap> kitaplar, List<Uye> uyeler) {
    List<OduncIslem> islemler = new ArrayList<>();
    try (BufferedReader okuyucu = new BufferedReader(new FileReader(dosyaAdi))) {
        String satir;
        while ((satir = okuyucu.readLine()) != null) {
            String[] parcalar = satir.split(",");
            
            int islemId = Integer.parseInt(parcalar[0]);
            int kitapId = Integer.parseInt(parcalar[1].split(":")[1].trim());
            int uyeId = Integer.parseInt(parcalar[2].split(":")[1].trim());
            String oduncTarihi = parcalar[3].split(":")[1].trim();
            String iadeTarihi = parcalar[4].split(":")[1].trim();
            boolean iadeEdildi = Boolean.parseBoolean(parcalar[5].split(":")[1].trim());

            Kitap kitap = kitaplar.stream().filter(k -> k.getKitapId() == kitapId).findFirst().orElse(null);
            Uye uye = uyeler.stream().filter(u -> u.getUyeId() == uyeId).findFirst().orElse(null);

            if (kitap != null && uye != null) {
                OduncIslem o = new OduncIslem( islemId, kitap, uye, java.time.LocalDate.parse(oduncTarihi), java.time.LocalDate.parse(iadeTarihi) );
                if (iadeEdildi) {
                    o.kitapIadeEt();
                }
                islemler.add(o);
            }
        }
    } catch (IOException e) {
        System.out.println("Ödünç işlemleri okunamadı: " + e.getMessage());
    }
    return islemler;
}

}
