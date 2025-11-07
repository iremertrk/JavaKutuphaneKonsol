public class Kitap {
    private int kitapId;
    private String ad;
    private String yazar;
    private String tur;
    private int yayinYili;
    private int adet;
    

    public Kitap(int kitapId, String ad, String yazar, String tur, int yayinYili, int adet) {
        this.kitapId = kitapId;
        this.ad = ad;
        this.yazar = yazar;
        this.tur = tur;
        this.yayinYili = yayinYili;
        this.adet = adet;
    }

    public int getKitapId() {
        return kitapId;
    }

    public void setKitapId(int kitapId) {
        this.kitapId = kitapId;
    }

    public String getAd() {
        return ad;
    }

    public void setAd(String ad) {
        this.ad = ad;
    }

    public String getYazar() {
        return yazar;
    }

    public void setYazar(String yazar) {
        this.yazar = yazar;
    }

    public String getTur() {
        return tur;
    }

    public void setTur(String yazar) {
        this.tur = tur;
    }

    public int getYayinYili() {
        return yayinYili;
    }

    public void setYayinYili(int yayinYili) {
        this.yayinYili = yayinYili;
    }

    public int getAdet() {
        return adet;
    }

    public void setAdet(int adet) {
        this.adet = adet;
    }

    public String getBilgiler() {
        return "ID: " + kitapId + ", Ad: " + ad + ", Yazar: " + yazar + ", Tür: " + tur + ", Yayın Yılı: " + yayinYili + ", Adet: " + adet;
        }

    public void stokGuncelle(int yeniAdet) {
        this.adet = yeniAdet;
    }
}
