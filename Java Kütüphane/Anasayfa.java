import java.util.Scanner;
public class Anasayfa {
    public static void main(String[] args) {
        Kutuphane kutuphane = new Kutuphane();
        Scanner scanner = new Scanner(System.in);
        boolean devam = true;

        while (devam) {
            System.out.println("\n KÜTÜPHANE YÖNETİM SİSTEMİ ");
            System.out.println("1 - Kitap Ekle");
            System.out.println("2 - Kitap Sil");
            System.out.println("3 - Kitap Güncelle");
            System.out.println("4 - Kitapları Listele");
            System.out.println("5 - Üye Ekle");
            System.out.println("6 - Üye Sil");
            System.out.println("7 - Üye Güncelle");
            System.out.println("8 - Üyeleri Listele");
            System.out.println("9 - Kitap Ödünç Ver");
            System.out.println("10 - Kitap İade Al");
            System.out.println("11 - Ödünç İşlemlerini Göster");
            System.out.println("12 - Stok Güncelle");
            System.out.println("0 - Çıkış");
            System.out.print("Seçiminizi giriniz: ");

            int secim = scanner.nextInt();
            scanner.nextLine();

            switch (secim) {
                case 1 -> {
                    System.out.print("Kitap ID: ");
                    int id = scanner.nextInt();
                    scanner.nextLine();
                    System.out.print("Adı: ");
                    String ad = scanner.nextLine();
                    System.out.print("Yazarı: ");
                    String yazar = scanner.nextLine();
                    System.out.print("Türü: ");
                    String tur = scanner.nextLine();
                    System.out.print("Yayın Yılı: ");
                    int yil = scanner.nextInt();
                    System.out.print("Adet: ");
                    int adet = scanner.nextInt();
                    kutuphane.kitapEkle(new Kitap(id, ad, yazar, tur, yil, adet));
                }
                case 2 -> {
                    System.out.print("Silinecek Kitap ID: ");
                    int id = scanner.nextInt();
                    kutuphane.kitapSil(id);
                }
                case 3 -> {
                    System.out.print("Güncellenecek Kitap ID: ");
                    int id = scanner.nextInt();
                    scanner.nextLine();
                    kutuphane.kitapGuncelle(id, scanner);
                }
                case 4 -> kutuphane.kitaplariListele();
                case 5 -> {
                    System.out.print("Üye ID: ");
                    int id = scanner.nextInt();
                    scanner.nextLine();
                    System.out.print("Ad Soyad: ");
                    String adSoyad = scanner.nextLine();
                    System.out.print("E-Posta: ");
                    String eposta = scanner.nextLine();
                    kutuphane.uyeEkle(new Uye(id, adSoyad, eposta));
                }
                case 6 -> {
                    System.out.print("Silinecek Üye ID: ");
                    int id = scanner.nextInt();
                    kutuphane.uyeSil(id);
                }
                case 7 -> {
                    System.out.print("Güncellenecek Üye ID: ");
                    int id = scanner.nextInt();
                    scanner.nextLine();
                    kutuphane.uyeGuncelle(id, scanner);
                }
                case 8 -> kutuphane.uyeleriListele();
                case 9 -> {
                    System.out.print("Kitap ID: ");
                    int kitapId = scanner.nextInt();
                    System.out.print("Üye ID: ");
                    int uyeId = scanner.nextInt();
                    kutuphane.kitapOduncVer(kitapId, uyeId);
                }
                case 10 -> {
                    System.out.print("İşlem ID: ");
                    int islemId = scanner.nextInt();
                    kutuphane.kitapIadeAl(islemId);
                } 
                case 11 -> kutuphane.oduncIslemleriniGoster();
                case 12 ->{
                    System.out.print("Kitap ID: ");
                    int stokId = scanner.nextInt();
                    System.out.print("Yeni Stok Adedi: ");
                    int yeniAdet = scanner.nextInt();
                    kutuphane.stokGuncelle(stokId, yeniAdet);
                }
                case 0 -> {
                    DosyaIslemleri.kitaplariYaz(kutuphane.getKitapListesi(), "kitaplar.txt");
                    DosyaIslemleri.uyeleriYaz(kutuphane.getUyeListesi(), "uyeler.txt");
                    DosyaIslemleri.oduncYaz(kutuphane.getOduncListesi(), "odunc.txt");

                    devam = false;
                    System.out.println("Programdan çıkılıyor...");
                }
                default -> System.out.println("Geçersiz seçim. Lütfen tekrar deneyin.");
            }
        }

        scanner.close();
    }
}
