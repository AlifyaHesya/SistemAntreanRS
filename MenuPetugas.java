public class MenuPetugas {
public static void menuPetugas() {
int pilih;
do {
System.out.println(
"\n===== MENU PETUGAS =====");
System.out.println("1. Lihat Antrian");
System.out.println("2. Lihat Pasien Berikutnya");
System.out.println("3. Panggil Pasien");
System.out.println("4. Riwayat Pasien");
System.out.println("0. Kembali");
pilih = Main.inputAngka(0, 4);
switch (pilih) {
case 1:
MenuAntrian.tampilkanSemuaAntrian();
break;
case 2:
lihatPasienBerikutnya();
break;
case 3:
panggilPasien();
break;
case 4:
tampilkanRiwayat();
break;
}
} while (pilih != 0);
}
// =========================
// PANGGIL PASIEN
// =========================
static void panggilPasien() {
System.out.println("\n=== PANGGIL PASIEN ===");
System.out.println("1. Poli Umum BPJS");
System.out.println("2. Poli Umum Umum");
System.out.println("3. Poli Anak BPJS");
System.out.println("4. Poli Anak Umum");
System.out.println("5. Poli Gigi BPJS");
System.out.println("6. Poli Gigi Umum");
System.out.println("7. Konfirmasi IGD Selesai");
int pilih = Main.inputAngka(1, 7);
Pasien pasien = null;
switch (pilih) {
case 1:
pasien = DataRS.umumBPJS.poll();
break;
case 2:
pasien = DataRS.umumUmum.poll();
break;
case 3:
pasien = DataRS.anakBPJS.poll();
break;
case 4:
pasien = DataRS.anakUmum.poll();
break;
case 5:
pasien = DataRS.gigiBPJS.poll();
break;
case 6:
pasien = DataRS.gigiUmum.poll();
break;
case 7:
if (!DataRS.ruangIGD.isEmpty()) {
pasien = DataRS.ruangIGD.remove(0);
System.out.println(
"\nPasien IGD selesai:");
System.out.println(pasien);
DataRS.riwayat.add(pasien);
// ambil prioritas berikutnya
if (!DataRS.antrianIGD.isEmpty()) {
Pasien next = DataRS.antrianIGD.poll();
DataRS.ruangIGD.add(next);
System.out.println(
"\nPasien prioritas masuk IGD:");
System.out.println(next);
}
}
else {
System.out.println(
"\nTidak ada pasien IGD.");
}
return;
}
if (pasien != null) {
System.out.println(
"\nMemanggil pasien:");
System.out.println(pasien);
DataRS.riwayat.add(pasien);
} else {
System.out.println(
"\nTidak ada antrean.");
}
}
// =========================
// PEEK PASIEN
// =========================
static void lihatPasienBerikutnya() {
System.out.println(
"\n=== PASIEN BERIKUTNYA ===");
System.out.println("1. Poli Umum BPJS");
System.out.println("2. Poli Umum Umum");
System.out.println("3. Poli Anak BPJS");
System.out.println("4. Poli Anak Umum");
System.out.println("5. Poli Gigi BPJS");
System.out.println("6. Poli Gigi Umum");
System.out.println("7. Prioritas IGD");
int pilih = Main.inputAngka(1, 7);
Pasien pasien = null;
switch (pilih) {
case 1:
pasien = DataRS.umumBPJS.peek();
break;
case 2:
pasien = DataRS.umumUmum.peek();
break;
case 3:
pasien = DataRS.anakBPJS.peek();
break;
case 4:
pasien = DataRS.anakUmum.peek();
break;
case 5:
pasien = DataRS.gigiBPJS.peek();
break;
case 6:
pasien = DataRS.gigiUmum.peek();
break;
case 7:
pasien = DataRS.antrianIGD.peek();
break;
}
if (pasien != null) {
System.out.println(
"\nPasien berikutnya:");
System.out.println(pasien);
} else {
System.out.println(
"\nTidak ada antrean.");
}
}
// =========================
// RIWAYAT
// =========================
static void tampilkanRiwayat() {
System.out.println(
"\n=== RIWAYAT PASIEN ===");
for (Pasien p : DataRS.riwayat) {
System.out.println(
p.toRiwayat());
}
}
}
