public class Jadwal {
    private String tanggal;
    private String waktu;
    private String stasiunTujuan;

    public Jadwal(String tanggal, String waktu, String stasiunTujuan) {
        this.tanggal = tanggal;
        this.waktu = waktu;
        this.stasiunTujuan = stasiunTujuan;
    }

    public String getInfoJadwal() {
        return tanggal + " " + waktu + " - Tujuan: " + stasiunTujuan;
    }
}
