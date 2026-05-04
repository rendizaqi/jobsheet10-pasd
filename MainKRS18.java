import java.util.Scanner;

public class MainKRS18 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        QueueKRS18 antrian = new QueueKRS18(10);
        int pilih;

        do {
            System.out.println("\n=== Sistem Antrian KRS DPA ===");
            System.out.println("1. Tambah Antrian Mahasiswa");
            System.out.println("2. Panggil Antrian (Proses 2 Mahasiswa)");
            System.out.println("3. Tampilkan Semua Antrian");
            System.out.println("4. Tampilkan 2 Antrian Terdepan");
            System.out.println("5. Tampilkan Antrian Terakhir");
            System.out.println("6. Cetak Laporan & Statistik");
            System.out.println("7. Kosongkan Antrian");
            System.out.println("0. Keluar");
            System.out.print("Pilih Menu: ");
            pilih = sc.nextInt();
            sc.nextLine();

            switch (pilih) {
                case 1:
                    System.out.print("NIM: "); String nim = sc.nextLine();
                    System.out.print("Nama: "); String nama = sc.nextLine();
                    System.out.print("Prodi: "); String prodi = sc.nextLine();
                    System.out.print("Kelas: "); String kelas = sc.nextLine();
                    antrian.enqueue(new TugasMahasiswa18(nim, nama, prodi, kelas));
                    break;
                case 2:
                    antrian.panggilKRS();
                    break;
                case 3:
                    antrian.tampilkanSemua();
                    break;
                case 4:
                    antrian.tampilkan2Terdepan();
                    break;
                case 5:
                    antrian.tampilkanTerakhir();
                    break;
                case 6:
                    antrian.cetakLaporan();
                    break;
                case 7:
                    antrian.clear();
                    break;
            }
        } while (pilih != 0);
        sc.close();
    }
}