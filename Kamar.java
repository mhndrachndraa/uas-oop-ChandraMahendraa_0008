public class Kamar {
    // composisi 
    private String tipe;
    private double hargaPerMalam;
    private int jumlahTersedia;
    private int counterKamar; 

    public Kamar(String tipe, double hargaPerMalam, int jumlahTersedia, int mulaiCounter) {
        this.tipe = tipe;
        this.hargaPerMalam = hargaPerMalam;
        this.jumlahTersedia = jumlahTersedia;
        this.counterKamar = mulaiCounter;
    }

    public String getTipe() { 
        return tipe; 
    }
    public double getHargaPerMalam() { 
        return hargaPerMalam; 
    }
    public int getJumlahTersedia() { 
        return jumlahTersedia; 
    }
    
    public void setJumlahTersedia(int jumlah) {
        this.jumlahTersedia = jumlah;
    }

    public String prosesGunakanKamar() {
        jumlahTersedia--;
        String idKamar = tipe + "0" + counterKamar;
        counterKamar++;
        return idKamar;
    }
}