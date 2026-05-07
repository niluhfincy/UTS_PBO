package id.my.tokobunga;

public class BungaHias extends Bunga implements AksiBunga {

    private String warna;

    public String getWarna() {
        return warna;
    }

    public void setWarna(String warna) {
        this.warna = warna;
    }

    // Implement Abstract
    @Override
    public void jenisBunga() {
        System.out.println("Jenis : Bunga Hias");
    }

    // Override
    @Override
    public void tampilkan() {
        super.tampilkan();
        jenisBunga();
        System.out.println("Warna : " + warna);
    }

    // Implement Interface
    @Override
    public void rawat() {
        System.out.println("Bunga hias perlu disiram setiap hari");
    }

    @Override
    public void kirim() {
        System.out.println("Bunga hias dikirim dengan pot");
    }
}