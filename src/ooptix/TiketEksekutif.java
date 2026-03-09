public class TiketEksekutif extends Tiket implements LayananEksklusif {
    public TiketEksekutif(String kodeTiket, Jadwal jadwal, double hargaDasar) throws DataTiketInvalidException {
        super(kodeTiket, jadwal, hargaDasar);
    }

    @Override
    public double hitungHarga() {
        return getHargaDasar() + 50000;
    }

    @Override
    public String getFasilitasTambahan() {
        return "Makan Siang";
    }
}
