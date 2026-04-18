package jawaban2;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String lanjut = "y";
        int totalKendaraan = 0;
        double totalPemasukan = 0;

        System.out.println("Welcome to ParkingChan");

        while (lanjut.equalsIgnoreCase("y")) {
            System.out.print("Enter vehicle type (Motor/Mobil/Truk): ");
            String jenis = scanner.nextLine();
            Kendaraan k = new Kendaraan(jenis);

            System.out.print("Enter Duration (Manual/Time): ");
            String tipeDurasi = scanner.nextLine();

            if (tipeDurasi.equalsIgnoreCase("Manual")) {
                System.out.print("Enter Duration (in hour): ");
                int durasi = scanner.nextInt();
                k.hitungDurasi(durasi);
            } else if (tipeDurasi.equalsIgnoreCase("Time")) {
                System.out.print("Enter entry time: ");
                int masuk = scanner.nextInt();
                System.out.print("Enter exit time : ");
                int keluar = scanner.nextInt();
                k.hitungDurasi(masuk, keluar);
            }
            scanner.nextLine();

            double biaya = k.hitungBiayaParkir();
            totalKendaraan++;
            totalPemasukan += biaya;

            System.out.println("---- PARKING SUMMARY ----");
            System.out.println("Vehicle Type : " + k.getJenis());
            System.out.println("Parking Time : " + k.getDurasi() + " hour(s)");
            System.out.println("Total Fee    : Rp" + biaya);

            System.out.print("Add another vehicle? (y/n): ");
            lanjut = scanner.nextLine();
        }

        System.out.println("=== FINAL REPORT ===");
        System.out.println("Total Vehicle Final    : " + totalKendaraan);
        System.out.println("Total Parking Fees Final : " + totalPemasukan);
        System.out.println("Thank You.....");

        scanner.close();
    }
}