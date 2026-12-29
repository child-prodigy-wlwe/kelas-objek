public class Kendaraan {
    private String nama;
    private int tahunProduksi;

    public Kendaraan(String nama, int tahunProduksi) {
        this.nama = nama;
        this.tahunProduksi = tahunProduksi;
    }

    public int umur(int tahunIni) {
        return tahunIni - tahunProduksi;
    }

    @Override
    public String toString() {
        return "Kendaraan: " + nama + ", Tahun produksi: " + tahunProduksi;
    }
}
