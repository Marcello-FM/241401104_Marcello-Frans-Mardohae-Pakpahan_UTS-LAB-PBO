package jawaban2;

public class Kendaraan {
    private String jenis;
    private int durasi;
    private double biayaPerJam;

    public Kendaraan(String jenis) {
        this.jenis = jenis;
        tentukanBiaya();
    }

    private void tentukanBiaya() {
        if (jenis.equalsIgnoreCase("Motor")) {
            biayaPerJam = 2000.0;
        } else if (jenis.equalsIgnoreCase("Mobil")) {
            biayaPerJam = 5000.0;
        } else if (jenis.equalsIgnoreCase("Truk")) {
            biayaPerJam = 10000.0;
        }
    }

    // kalau pengunjung langsung sebutin lama parkirnya (input manual)
    public void hitungDurasi(int durasiManual) {
        this.durasi = durasiManual;
    }

    // kalau butuh dihitung otomatis dari selisih jam masuk dan keluar
    public void hitungDurasi(int jamMasuk, int jamKeluar) {
        this.durasi = jamKeluar - jamMasuk;
    }

    public double hitungBiayaParkir() {
        // kasih apresiasi (diskon 10%) buat yang parkir lebih dari 5 jam
        double total = durasi * biayaPerJam;
        if (durasi > 5) {
            total = total - (total * 0.10);
        }
        return total;
    }

    public String getJenis() {
        return jenis;
    }

    public int getDurasi() {
        return durasi;
    }
}