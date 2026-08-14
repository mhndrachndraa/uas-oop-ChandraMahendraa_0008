import java.util.ArrayList;
import java.io.FileWriter;
import java.io.File;
import java.util.Scanner; 

public class Hotel {
    private ArrayList<Kamar> daftarKamar = new ArrayList<>(); // agregasi

    public void tambahKamar(Kamar kamar) {
        daftarKamar.add(kamar); // agregasi
    }

    public Kamar cekKetersediaan(String tipe) {
        for (int i = 0; i < daftarKamar.size(); i++) {
            Kamar k = daftarKamar.get(i);
            if (k.getTipe().equals(tipe) && k.getJumlahTersedia() > 0) {
                return k;
            }
        }
        return null;
    }
    
    public void setKamarHabis(String tipe) {
        for (int i = 0; i < daftarKamar.size(); i++) {
            if (daftarKamar.get(i).getTipe().equals(tipe)) {
                daftarKamar.get(i).setJumlahTersedia(0);
            }
        }
    }

    public void simpanTransaksi(String data) {
        try {
            FileWriter writer = new FileWriter("reservasi_hotel.txt", true);
            writer.write(data + "\n");
            writer.close();
            System.out.println("Data transaksi otomatis tersimpan ke reservasi_hotel.txt");
        } catch (Exception e) {
            System.out.println("Gagal menyimpan data ke file.");
        }
    }
    public void bacaRiwayatTransaksi() {
        System.out.println("== RIWAYAT TRANSAKSI DARI FILE ==");
        try {
            File file = new File("reservasi_hotel.txt");
            if (!file.exists()) {
                System.out.println("Belum ada data transaksi. File belum terbentuk.");
                return;
            }
            
            Scanner fileReader = new Scanner(file);
            while (fileReader.hasNextLine()) {
                String baris = fileReader.nextLine();
                System.out.println(baris);
            }
            fileReader.close();
        } catch (Exception e) {
            System.out.println("Terjadi kesalahan saat membaca file!");
        }
    }
}