package id.my.tokobunga;

public abstract class Bunga {

    protected String nama;
    protected int harga;
    protected int stok;

    // Getter
    public String getNama() {
        return nama;
    }

    public int getHarga() {
        return harga;
    }

    public int getStok() {
        return stok;
    }

    // Setter
    public void setNama(String nama) {
        this.nama = nama;
    }

    public void setHarga(int harga) {
        this.harga = harga;
    }

    public void setStok(int stok) {
        this.stok = stok;
    }

    // Method biasa
    public void tampilkan() {
        System.out.println("Nama  : " + nama);
        System.out.println("Harga : " + harga);
        System.out.println("Stok  : " + stok);
    }

    public void tampilkan(String tambahan) {
        tampilkan();
        System.out.println("Keterangan : " + tambahan);
    }

    // Abstract Method
    public abstract void jenisBunga();
}