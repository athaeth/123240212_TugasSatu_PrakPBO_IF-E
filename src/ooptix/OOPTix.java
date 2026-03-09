import java.util.Scanner;

public class OOPTix {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Tiket[] daftarTiket = new Tiket[100];
        int jumlah = 0;
        int inputKe = 1;

        System.out.println("=== TERMINAL LOKET OOP TIX ===");

        while (jumlah < 100) {
            System.out.println("\n--- Input Tiket Ke-" + inputKe + " ---");

            try {
                System.out.print("Kode Booking (Awali 'TIX') : ");
                String kode = sc.nextLine();

                System.out.print("Tanggal (DD/MM/YYYY)       : ");
                String tanggal = sc.nextLine();

                System.out.print("Waktu Keberangkatan        : ");
                String waktu = sc.nextLine();

                System.out.print("Stasiun Tujuan             : ");
                String stasiun = sc.nextLine();

                System.out.print("Harga Dasar (Rp)           : ");
                double harga = Double.parseDouble(sc.nextLine());

                System.out.print("Kelas (1=Eko, 2=Eks, 3=Lux): ");
                int kelas = Integer.parseInt(sc.nextLine());

                Jadwal jadwal = new Jadwal(tanggal, waktu, stasiun);
                Tiket tiket;

                if (kelas == 1) {
                    tiket = new TiketEkonomi(kode, jadwal, harga);
                } else if (kelas == 2) {
                    tiket = new TiketEksekutif(kode, jadwal, harga);
                } else if (kelas == 3) {
                    tiket = new TiketLuxury(kode, jadwal, harga);
                } else {
                    System.out.println("[ERROR SISTEM] Pilihan kelas tidak valid!");
                    System.out.print("\nCetak tiket lain? (y/n): ");
                    String lanjut = sc.nextLine();
                    if (!lanjut.equalsIgnoreCase("y")) break;
                    continue;
                }

                daftarTiket[jumlah] = tiket;
                jumlah++;
                inputKe++;
                System.out.println("[INFO] Tiket berhasil diterbitkan.");

            } catch (DataTiketInvalidException e) {
                System.out.println("[DITOLAK] " + e.getMessage());
            } catch (NumberFormatException e) {
                System.out.println("[ERROR SISTEM] Input harga/kelas harus berupa angka!");
            }

            System.out.print("\nCetak tiket lain? (y/n): ");
            String lanjut = sc.nextLine();
            if (!lanjut.equalsIgnoreCase("y")) break;
        }

        System.out.println("\n========================================");
        System.out.println("           REKAPITULASI TIKET");
        System.out.println("========================================");

        if (jumlah == 0) {
            System.out.println("Belum ada tiket yang diterbitkan.");
        } else {
            for (int i = 0; i < jumlah; i++) {
                Tiket t = daftarTiket[i];
                System.out.println("Kode Booking : " + t.getKodeTiket());
                System.out.println("Jadwal       : " + t.getJadwal().getInfoJadwal());
                System.out.println("Total Harga  : Rp " + t.hitungHarga());
                if (t instanceof LayananEksklusif) {
                    System.out.println("Fasilitas    : " + ((LayananEksklusif) t).getFasilitasTambahan());
                }
                System.out.println("----------------------------------------");
            }
        }

        System.out.println("Sesi loket diakhiri.");
        sc.close();
    }
}
