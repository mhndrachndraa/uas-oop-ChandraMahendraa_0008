public class TamuMember extends Tamu {
    private String idMember;

    private static int counterMember = 0001; 

    public TamuMember(String nama, String nomorIdentitas, String tipeKamarDiminta, int jumlahMalam) {
        super(nama, nomorIdentitas, tipeKamarDiminta, jumlahMalam);
        this.idMember = "MEMBER" + counterMember + "AB"; 
        counterMember++;
    }

    @Override // mte
    public double hitungBiaya(double hargaKamar) {

        double hargaDiskon = hargaKamar - 50000;
        if (hargaDiskon < 0) {
            hargaDiskon = 0;
        }
        return hargaDiskon * jumlahMalam;
    }

    @Override
    public String getJenis() {
        return "Member";
    }
    
    public String getIdMember() {
        return idMember;
    }
}