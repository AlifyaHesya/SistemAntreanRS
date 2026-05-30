import java.util.Scanner;

public class Main {

    static Scanner in = new Scanner(System.in);

    public static void main(String[] args) {

        int pilih;

        do {

            System.out.println(
                    "\n===== SISTEM ANTRIAN RUMAH SAKIT =====");

            System.out.println("1. Pasien");
            System.out.println("2. Petugas");
            System.out.println("0. Keluar");

            pilih = inputAngka(0, 2);

            switch (pilih) {

                case 1:
                    MenuPasien.menuPasien();
                    break;

                case 2:
                    MenuPetugas.menuPetugas();
                    break;

                case 0:
                    System.out.println(
                            "Program selesai.");
                    break;
            }

        } while (pilih != 0);
    }

    // =========================
    // INPUT ANGKA
    // =========================

    public static int inputAngka(
            int min,
            int max) {

        int x;

        while (true) {

            System.out.print(
                    "Pilih (" +
                            min +
                            "-" +
                            max +
                            "): ");

            try {

                x = Integer.parseInt(
                        in.nextLine());

                if (x >= min && x <= max) {
                    return x;
                }

                System.out.println(
                        "Masukkan angka yang tersedia.");

            } catch (Exception e) {

                System.out.println(
                        "Input harus angka.");
            }
        }
    }
}
