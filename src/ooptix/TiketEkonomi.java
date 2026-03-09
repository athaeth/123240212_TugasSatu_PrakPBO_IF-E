public class TiketEkonomi extends Tiket {
    public TiketEkonomi(String kodeTiket, Jadwal jadwal, double hargaDasar) throws DataTiketInvalidException {
        super(kodeTiket, jadwal, hargaDasar);
    }

    @Override
    public double hitungHarga() {
        return getHargaDasar();
    }
}
