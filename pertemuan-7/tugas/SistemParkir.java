import java.util.Scanner;

public class SistemParkir {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.println("=== Sistem Parkir Mall XYZ ===");
        System.out.println("1. Masuk Parkir");
        System.out.println("2. Keluar & Bayar");
        System.out.print("Pilih menu (1/2): ");
        int menu = input.nextInt();

        if (menu == 1) {
            System.out.println("Silahkan ambil karcis Anda. Selamat berbelanja!");
        } else if (menu == 2) {
            System.out.println("\n--- Proses Pembayaran ---");
            
            // Memilih Jenis Kendaraan
            System.out.println("Jenis Kendaraan:");
            System.out.println("1. Motor");
            System.out.println("2. Mobil");
            System.out.print("Pilih jenis (1-2): ");
            int jenisKendaraan = input.nextInt();

            // Memasukkan Durasi
            System.out.print("Lama Parkir (dalam jam): ");
            int durasi = input.nextInt();

            String kendaraanStr = "";
            int tarifPerJam = 0;
            int totalBayar = 0;

            // Logika Switch-Case untuk menentukan tarif per jam
            switch (jenisKendaraan) {
                case 1:
                    kendaraanStr = "Motor";
                    tarifPerJam = 2000;
                    break;
                case 2:
                    kendaraanStr = "Mobil";
                    tarifPerJam = 5000;
                    break;
                default:
                    kendaraanStr = "Tidak Diketahui";
                    tarifPerJam = 0;
                    break;
            }

            // Perhitungan Total
            totalBayar = durasi * tarifPerJam;

            // Output Struk Pembayaran
            System.out.println("\n--- Ringkasan Biaya ---");
            System.out.println("Kendaraan    : " + kendaraanStr);
            System.out.println("Durasi       : " + durasi + " Jam");
            System.out.println("Tarif/Jam    : Rp" + tarifPerJam);
            System.out.println("-----------------------");
            System.out.println("TOTAL BAYAR  : Rp" + totalBayar);
            System.out.println("-----------------------");
            
        } else {
            System.out.println("Menu tidak tersedia.");
        }

        input.close();
    }
}