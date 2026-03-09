public abstract class Tiket {
    private String kodeTiket;
    private Jadwal jadwal;
    private double hargaDasar;

    public Tiket(String kodeTiket, Jadwal jadwal, double hargaDasar) throws DataTiketInvalidException {
        if (hargaDasar <= 0) {
            throw new DataTiketInvalidException("Harga dasar harus lebih dari 0.");
        }
        if (!kodeTiket.startsWith("TIX")) {
            throw new DataTiketInvalidException("Kode booking wajib diawali 'TIX'.");
        }
        this.kodeTiket = kodeTiket;
        this.jadwal = jadwal;
        this.hargaDasar = hargaDasar;
    }

    public String getKodeTiket() {
        return kodeTiket;
    }

    public Jadwal getJadwal() {
        return jadwal;
    }

    public double getHargaDasar() {
        return hargaDasar;
    }

    public abstract double hitungHarga();
}
