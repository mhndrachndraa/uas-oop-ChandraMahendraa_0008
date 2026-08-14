import java.util.Scanner;

public class Main {
    
    public static Tamu buatTamu(int pilihanJenis, String nama, String identitas, String tipeKamar, int malam) throws Exception {
        Tamu tamuBaru = null;
        switch (pilihanJenis) {
            case 1:
                tamuBaru = new TamuReguler(nama, identitas, tipeKamar, malam);
                break;
            case 2:
                tamuBaru = new TamuMember(nama, identitas, tipeKamar, malam);
                break;
            default:
                throw new Exception("Pilihan jenis tamu tidak valid");
        }
        return tamuBaru;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Hotel hotel = new Hotel();
        
        hotel.tambahKamar(new Kamar("Deluxe", 700000, 5, 2));
        hotel.tambahKamar(new Kamar("Superior", 500000, 3, 1));
        
        Resepsionis resepsionis = new Resepsionis("Sarah");
        boolean berjalan = true;

        while (berjalan) {
            tampilkanMenu();
            String pilihan = scanner.nextLine().trim();

            switch (pilihan) {
                case "1":
                    menuReservasi(scanner, 1, hotel, resepsionis);
                    break;
                case "2":
                    menuReservasi(scanner, 2, hotel, resepsionis);
                    break;
                case "3":
                    hotel.bacaRiwayatTransaksi();
                    break;
                case "0":
                    berjalan = false;
                    System.out.println("Terima kasih, sistem reservasi ditutup.");
                    break;
                default:
                    System.out.println("Pilihan tidak valid, coba lagi.");
            }
            System.out.println();
        }
        scanner.close();
    }

    private static void tampilkanMenu() {
        System.out.println("== SISTEM RESERVASI HOTEL WISATA INN ==");
        System.out.println("1. Proses Reservasi Tamu Reguler");
        System.out.println("2. Proses Reservasi Tamu Member");
        System.out.println("3. Tampilkan Riwayat Transaksi");
        System.out.println("0. Keluar");
        System.out.print("Pilih menu: ");
    }

    private static void menuReservasi(Scanner scanner, int jenisTamu, Hotel hotel, Resepsionis resepsionis) {
        System.out.println("== INPUT DATA RESERVASI ==");
        System.out.print("Nama Tamu: ");
        String nama = scanner.nextLine().trim();
        
        String identitas = "-";
        if (jenisTamu == 1) { 
            System.out.print("No. Identitas: ");
            identitas = scanner.nextLine().trim();
        }
        
        System.out.print("Tipe Kamar (Deluxe/Superior) : ");
        String tipeKamar = scanner.nextLine().trim();
        
        System.out.print("Jumlah Malam: ");
        int malam = 0;
        try {
            malam = Integer.parseInt(scanner.nextLine().trim());
        } catch (Exception e) {
            System.out.println("Status Reservasi : Gagal");
            System.out.println("Alasan : Input malam harus berupa angka!");
            return;
        }

        try {
            Tamu tamu = buatTamu(jenisTamu, nama, identitas, tipeKamar, malam);
            resepsionis.prosesReservasi(tamu, hotel);
            
        } catch (Exception e) {
            resepsionis.cetakGagal(e.getMessage());
        }
    }
}