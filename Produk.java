public class Produk {
    private String nama;
    private int stok;

    public Produk(String nama, int stok) {
        this.nama = nama;
        this.stok = stok;
    }

    public boolean kurangiStok(int jumlah) {
        if (jumlah <= 0) {
            System.out.println("Jumlah pengurangan harus lebih dari 0.");
            return false;
        }

        if (jumlah > stok) {
            System.out.println("Stok " + nama + " tidak mencukupi.");
            return false;
        }

        stok -= jumlah;
        return true;
    }

    public void tampil() {
        System.out.println(nama + " - Stok: " + stok);
    }
}
