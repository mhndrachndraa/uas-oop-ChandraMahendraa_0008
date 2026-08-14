public class Resepsionis {
    private String nama;

    public Resepsionis(String nama) {
        this.nama = nama;
    }

    public void prosesReservasi(Tamu tamu, Hotel hotel) {
        try {
            Kamar kamar = hotel.cekKetersediaan(tamu.getTipeKamarDiminta());

            if (kamar == null) {
                throw new Exception("Kamar " + tamu.getTipeKamarDiminta() + " tidak tersedia");
            }


            System.out.println("Resepsionis : " + this.nama);
            System.out.println("Tamu : " + tamu.getNama());
            System.out.println("Jenis : " + tamu.getJenis());
            
           
            if (tamu instanceof TamuMember) {
                System.out.println("No. Keanggotaan: " + ((TamuMember) tamu).getIdMember());
                System.out.println("Tipe Kamar : " + tamu.getTipeKamarDiminta());
                System.out.println("Jumlah Malam: " + tamu.getJumlahMalam());
            } else {
                System.out.println("Tipe Kamar : " + tamu.getTipeKamarDiminta());
                System.out.println("Jumlah Malam: " + tamu.getJumlahMalam());
                System.out.println("No. Identitas: " + tamu.getNomorIdentitas());
            }
            System.out.println();

            double biaya = tamu.hitungBiaya(kamar.getHargaPerMalam());
            String kamarDigunakan = kamar.prosesGunakanKamar();
            tamu.buatBukti(biaya, kamarDigunakan);

            System.out.println("Status Reservasi : Berhasil");
            System.out.println("Kamar Digunakan : " + kamarDigunakan);
            System.out.println("Total Biaya : Rp" + biaya);

            hotel.simpanTransaksi("Transaksi: " + tamu.getNama() + " - " + kamarDigunakan);

        } catch (Exception e) {
            cetakGagal(e.getMessage());
        }
    }
    public void cetakGagal(String alasan) {
        System.out.println("Status Reservasi : Gagal");
        System.out.println("Alasan : " + alasan);
    }
}