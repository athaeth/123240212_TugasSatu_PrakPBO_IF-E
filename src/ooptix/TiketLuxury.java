public class TiketLuxury extends Tiket implements LayananEksklusif {
    public TiketLuxury(String kodeTiket, Jadwal jadwal, double hargaDasar) throws DataTiketInvalidException {
        super(kodeTiket, jadwal, hargaDasar);
    }

    @Override
    public double hitungHarga() {
        return getHargaDasar() + 150000;
    }

    @Override
    public String getFasilitasTambahan() {
        return "Makan Siang dan Kursi Sleeper";
    }
}
