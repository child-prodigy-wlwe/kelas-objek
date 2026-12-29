public class Pelanggan {
    private String nama;
    private static int jumlahObjek = 0;

    public Pelanggan(String nama) {
        this.nama = nama;
        jumlahObjek++;
    }

    public static int getJumlahObjek() {
        return jumlahObjek;
    }

    public void tampil() {
        System.out.println("Nama pelanggan: " + nama);
    }
}
