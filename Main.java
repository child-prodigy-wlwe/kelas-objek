import java.time.Year;

public class Main {
    public static void main(String[] args) {
        // 1. Menguji class Buku
        System.out.println("=== 1. CLASS BUKU ===");
        Buku buku = new Buku("Belajar Java", "Andi", 75000);
        buku.tampil();

        // 2. Menguji class Lingkaran
        System.out.println("\n=== 2. CLASS LINGKARAN ===");
        Lingkaran lingkaran = new Lingkaran(7);
        System.out.printf("Luas lingkaran      : %.2f%n", lingkaran.luas());
        System.out.printf("Keliling lingkaran  : %.2f%n", lingkaran.keliling());

        // 3. Menguji class PersegiPanjang
        System.out.println("\n=== 3. CLASS PERSEGI PANJANG ===");
        PersegiPanjang pp = new PersegiPanjang(10, 10);
        System.out.println("Luas       : " + pp.luas());
        System.out.println("Keliling   : " + pp.keliling());
        System.out.println("Persegi?   : " + pp.persegi());

        // 4. Menguji class Mahasiswa
        System.out.println("\n=== 4. CLASS MAHASISWA ===");
        Mahasiswa mahasiswa = new Mahasiswa("Maulana", 3.75);
        mahasiswa.tampil();
        mahasiswa.setIpk(4.5); // Nilai ini ditolak karena lebih dari 4.
        mahasiswa.tampil();

        // 5. Menguji class Produk yang disimpan dalam array
        System.out.println("\n=== 5. CLASS PRODUK ===");
        Produk[] daftarProduk = {
            new Produk("Keyboard", 10),
            new Produk("Mouse", 15),
            new Produk("Monitor", 5)
        };

        System.out.println("Stok sebelum dikurangi:");
        for (Produk produk : daftarProduk) {
            produk.tampil();
        }

        daftarProduk[0].kurangiStok(2);

        System.out.println("Stok setelah Keyboard dikurangi 2:");
        for (Produk produk : daftarProduk) {
            produk.tampil();
        }

        // 6. Menguji class Kendaraan
        System.out.println("\n=== 6. CLASS KENDARAAN ===");
        Kendaraan kendaraan = new Kendaraan("Honda Civic", 2020);
        int tahunIni = Year.now().getValue();
        System.out.println(kendaraan.toString());
        System.out.println("Umur kendaraan: " + kendaraan.umur(tahunIni) + " tahun");

        // 7. Menguji class Pelanggan dengan penghitung static
        System.out.println("\n=== 7. CLASS PELANGGAN ===");
        Pelanggan pelanggan1 = new Pelanggan("Budi");
        Pelanggan pelanggan2 = new Pelanggan("Siti");
        Pelanggan pelanggan3 = new Pelanggan("Andi");

        pelanggan1.tampil();
        pelanggan2.tampil();
        pelanggan3.tampil();
        System.out.println("Jumlah objek Pelanggan: " + Pelanggan.getJumlahObjek());
    }
}
