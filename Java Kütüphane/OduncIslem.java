import java.time.LocalDate;
public class OduncIslem {
    private int islemId;
    private Kitap kitap;
    private Uye uye;
    private LocalDate oduncTarihi;
    private LocalDate iadeTarihi;
    private boolean iadeEdildiMi;

    public OduncIslem(int islemId, Kitap kitap, Uye uye, LocalDate oduncTarihi, LocalDate iadeTarihi) {
        this.islemId = islemId;
        this.kitap = kitap;
        this.uye = uye;
        this.oduncTarihi = oduncTarihi;
        this.iadeTarihi = iadeTarihi;
        this.iadeEdildiMi = false;
    }

    public int getIslemId() {
        return islemId;
    }

    public Kitap getKitap() {
        return kitap;
    }

    public Uye getUye() {
        return uye;
    }

    public LocalDate getOduncTarihi() {
        return oduncTarihi;
    }

    public LocalDate getIadeTarihi() {
        return iadeTarihi;
    }

    public boolean isIadeEdildiMi() {
        return iadeEdildiMi;
    }

    public void kitapIadeEt() {
        this.iadeEdildiMi = true;
    }

    public String islemBilgisi() {
        return "İşlem ID: " + islemId +
                ", Kitap: [" + kitap.getBilgiler() + "]" +
                ", Üye: [" + uye.getBilgiler() + "]" +
                ", Ödünç Tarihi: " + oduncTarihi +
                ", İade Tarihi: " + iadeTarihi +
                ", İade Durumu: " + (iadeEdildiMi ? "İade Edildi" : "İade Edilmedi");
    }
}
