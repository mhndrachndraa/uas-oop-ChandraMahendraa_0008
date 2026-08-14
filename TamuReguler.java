public class TamuReguler extends Tamu {

    public TamuReguler(String nama, String nomorIdentitas, String tipeKamarDiminta, int jumlahMalam) {
        super(nama, nomorIdentitas, tipeKamarDiminta, jumlahMalam);
    }

    @Override
    public double hitungBiaya(double hargaKamar) { // methode overriding
        return hargaKamar * jumlahMalam;
    }

    @Override
    public String getJenis() { // methode overriding
        return "Reguler";
    }
}