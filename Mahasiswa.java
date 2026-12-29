public class Mahasiswa {
    private String nama;
    private double ipk;

    public Mahasiswa(String nama, double ipk) {
        this.nama = nama;
        setIpk(ipk);
    }

    public boolean setIpk(double ipkBaru) {
        if (ipkBaru < 0 || ipkBaru > 4) {
            System.out.println("IPK ditolak. Nilai harus antara 0 sampai 4.");
            return false;
        }

        ipk = ipkBaru;
        return true;
    }

    public void tampil() {
        System.out.println("Nama : " + nama);
        System.out.println("IPK  : " + ipk);
    }
}
