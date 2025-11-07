public class Uye {
    private int uyeId;
    private String adSoyad;
    private String eposta;

    public Uye(int uyeId, String adSoyad, String eposta) {
        this.uyeId = uyeId;
        this.adSoyad = adSoyad;
        this.eposta = eposta;
    }

    public int getUyeId() {
        return uyeId;
    }
    
    public void setUyeId(int uyeId) {
        this.uyeId = uyeId;
    }

    public String getAdSoyad() {
        return adSoyad;
    }

    public void setAdSoyad(String adSoyad) {
        this.adSoyad = adSoyad;
    }

    public String getEposta() {
        return eposta;
    }

    public void setEposta(String eposta) {
        this.eposta = eposta;
    }

    public String getBilgiler() {
        return "ID: " + uyeId + ", Ad Soyad: " + adSoyad + ", E-Posta: " + eposta; 
        }
}
