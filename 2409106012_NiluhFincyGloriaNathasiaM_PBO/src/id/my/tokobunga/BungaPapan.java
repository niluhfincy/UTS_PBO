package id.my.tokobunga;

public class BungaPapan extends Bunga implements AksiBunga {

    private String ucapan;

    public String getUcapan() {
        return ucapan;
    }

    public void setUcapan(String ucapan) {
        this.ucapan = ucapan;
    }

    // Implement Abstract
    @Override
    public void jenisBunga() {
        System.out.println("Jenis : Bunga Papan");
    }

    // Override
    @Override
    public void tampilkan() {
        super.tampilkan();
        jenisBunga();
        System.out.println("Ucapan: " + ucapan);
    }

    // Implement Interface
    @Override
    public void rawat() {
        System.out.println("Bunga papan tidak perlu sering disiram");
    }

    @Override
    public void kirim() {
        System.out.println("Bunga papan dikirim menggunakan kendaraan besar");
    }
}