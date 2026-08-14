public abstract class Tamu { // absract class

    protected String nama; // encapsulation
    protected String nomorIdentitas;// encapsulation
    protected String tipeKamarDiminta; // encapsulation
    protected int jumlahMalam; // encapsulation

    protected BuktiReservasi bukti; // komposisi

    public Tamu(String nama, String nomorIdentitas, String tipeKamarDiminta, int jumlahMalam){
        this.nama = nama;
        this.nomorIdentitas = nomorIdentitas;
        this.tipeKamarDiminta = tipeKamarDiminta;
        this.jumlahMalam = jumlahMalam;
    }
    
    public abstract double hitungBiaya( // method abstract
        double hargaKamar
    );
    public abstract String getJenis(); // method abstract

    public void buatBukti(double totalBiaya, String kamarDigunakan) {
        this.bukti = new BuktiReservasi(totalBiaya, kamarDigunakan);
    }

    public String getNama() { // getter
        return nama; 
    }
    public String getNomorIdentitas() {  // getter
        return nomorIdentitas; 
    }
    public String getTipeKamarDiminta() { // getter
        return tipeKamarDiminta; 
    }
    public int getJumlahMalam() { // getter
        return jumlahMalam; 

    }

    protected class BuktiReservasi { // komposisi
        double totalBiaya;
        String kamarDigunakan;
        
        public BuktiReservasi(double total, String kamar) {
            this.totalBiaya = total;
            this.kamarDigunakan = kamar;
        }
    }
}