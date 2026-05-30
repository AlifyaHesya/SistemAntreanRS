import java.util.Scanner;
public class MenuPasien {
static Scanner in = new Scanner(System.in);
public static void menuPasien() {
int pilih;
do {
System.out.println("\n===== MENU PASIEN =====");
System.out.println("1. Registrasi");
System.out.println("2. Lihat Antrian");
System.out.println("3. Riwayat Pasien");
System.out.println("0. Kembali");
pilih = Main.inputAngka(0, 3);
switch (pilih) {
case 1:
registrasi();
break;
case 2:
lihatAntrianPasien();
break;
case 3:
riwayatPasien();
break;
}
} while (pilih != 0);
}
// =========================
// REGISTRASI
// =========================
static void registrasi() {
while (true) {
System.out.print("Nama: ");
String nama = in.nextLine();
System.out.print("Tanggal Pendaftaran: ");
String tanggal = in.nextLine();
System.out.println("\nJenis Pasien");
System.out.println("1. BPJS");
System.out.println("2. UMUM");
int jp = Main.inputAngka(1, 2);
JenisPasien jenisPasien;
if (jp == 1) {
jenisPasien = JenisPasien.BPJS;
}
else {
jenisPasien = JenisPasien.UMUM;
}
System.out.println("\nPilih Layanan");
System.out.println("1. IGD");
System.out.println("2. Poli Umum");
System.out.println("3. Poli Anak");
System.out.println("4. Poli Gigi");
int poli = Main.inputAngka(1, 4);
// =====================================
// KONFIRMASI DATA
// =====================================
System.out.println("\n===== KONFIRMASI DATA =====");
System.out.println("Nama: " + nama);
System.out.println("Tanggal: " + tanggal);
System.out.println("Jenis Pasien: " + jenisPasien);
if (poli == 1) {
System.out.println("Layanan: IGD");
} else if (poli == 2) {
System.out.println("Layanan: Poli Umum");
} else if (poli == 3) {
System.out.println("Layanan: Poli Anak");
} else {
System.out.println("Layanan: Poli Gigi");
}
System.out.println("\n1. Ya");
System.out.println("2. Tidak");
int konfirmasi = Main.inputAngka(1, 2);
if (konfirmasi == 2) {
System.out.println(
"\nSilakan input ulang data.\n");
continue;
}
// =====================================
// IGD
// =====================================
if (poli == 1) {
// IGD MASIH TERSEDIA
if (DataRS.ruangIGD.size() < 3) {
Pasien pasien = new Pasien(
nama,
tanggal,
jenisPasien);
DataRS.ruangIGD.add(pasien);
System.out.println(
"\n=== REGISTRASI BERHASIL ===");
System.out.println(
"Kode Pendaftaran: " +
pasien.getKodePendaftaran());
System.out.println(
"Nama: " +
pasien.getNama());
System.out.println(
"Layanan: IGD");
System.out.println(
"Status: Sedang ditangani");
break;
}
// IGD PENUH
else {
System.out.println(
"\nIGD penuh.");
System.out.println(
"Pilih penyakit pasien:");
PenyakitIGD[] daftar = PenyakitIGD.values();
for (int i = 0; i < daftar.length; i++) {
System.out.println(
(i + 1) +
". " +
daftar[i].getNama());
}
int pilihPenyakit = Main.inputAngka(
1,
daftar.length);
PenyakitIGD penyakit = daftar[pilihPenyakit - 1];
Pasien pasien = new Pasien(
nama,
tanggal,
jenisPasien,
penyakit);
DataRS.antrianIGD.add(pasien);
System.out.println(
"\n=== REGISTRASI BERHASIL ===");
System.out.println(
"Kode Pendaftaran: " +
pasien.getKodePendaftaran());
System.out.println(
"Nama: " +
pasien.getNama());
System.out.println(
"Layanan: IGD - " +
penyakit.getNama());
System.out.println(
"Nomor Antrian: " +
DataRS.antrianIGD.size());
break;
}
}
// =====================================
// POLI UMUM
// =====================================
else if (poli == 2) {
System.out.print(
"Keluhan: ");
String keluhan = in.nextLine();
Pasien pasien = new Pasien(
nama,
tanggal,
keluhan,
jenisPasien,
JenisPoli.UMUM);
if (jenisPasien == JenisPasien.BPJS) {
DataRS.umumBPJS.add(pasien);
System.out.println(
"\n=== REGISTRASI BERHASIL ===");
System.out.println(
"Kode Pendaftaran: " +
pasien.getKodePendaftaran());
System.out.println(
"Nama: " +
pasien.getNama());
System.out.println(
"Layanan: Poli Umum BPJS");
System.out.println(
"Nomor Antrian: " +
DataRS.umumBPJS.size());
} else {
DataRS.umumUmum.add(pasien);
System.out.println(
"\n=== REGISTRASI BERHASIL ===");
System.out.println(
"Kode Pendaftaran: " +
pasien.getKodePendaftaran());
System.out.println(
"Nama: " +
pasien.getNama());
System.out.println(
"Layanan: Poli Umum Umum");
System.out.println(
"Nomor Antrian: " +
DataRS.umumUmum.size());
}
break;
}
// =====================================
// POLI ANAK
// =====================================
else if (poli == 3) {
System.out.print(
"Keluhan: ");
String keluhan = in.nextLine();
Pasien pasien = new Pasien(
nama,
tanggal,
keluhan,
jenisPasien,
JenisPoli.ANAK);
if (jenisPasien == JenisPasien.BPJS) {
DataRS.anakBPJS.add(pasien);
System.out.println(
"\n=== REGISTRASI BERHASIL ===");
System.out.println(
"Kode Pendaftaran: " +
pasien.getKodePendaftaran());
System.out.println(
"Nama: " +
pasien.getNama());
System.out.println(
"Layanan: Poli Anak BPJS");
System.out.println(
"Nomor Antrian: " +
DataRS.anakBPJS.size());
} else {
DataRS.anakUmum.add(pasien);
System.out.println(
"\n=== REGISTRASI BERHASIL ===");
System.out.println(
"Kode Pendaftaran: " +
pasien.getKodePendaftaran());
System.out.println(
"Nama: " +
pasien.getNama());
System.out.println(
"Layanan: Poli Anak Umum");
System.out.println(
"Nomor Antrian: " +
DataRS.anakUmum.size());
}
break;
}
// =====================================
// POLI GIGI
// =====================================
else {
System.out.print(
"Keluhan: ");
String keluhan = in.nextLine();
Pasien pasien = new Pasien(
nama,
tanggal,
keluhan,
jenisPasien,
JenisPoli.GIGI);
if (jenisPasien == JenisPasien.BPJS) {
DataRS.gigiBPJS.add(pasien);
System.out.println(
"\n=== REGISTRASI BERHASIL ===");
System.out.println(
"Kode Pendaftaran: " +
pasien.getKodePendaftaran());
System.out.println(
"Nama: " +
pasien.getNama());
System.out.println(
"Layanan: Poli Gigi BPJS");
System.out.println(
"Nomor Antrian: " +
DataRS.gigiBPJS.size());
} else {
DataRS.gigiUmum.add(pasien);
System.out.println(
"\n=== REGISTRASI BERHASIL ===");
System.out.println(
"Kode Pendaftaran: " +
pasien.getKodePendaftaran());
System.out.println(
"Nama: " +
pasien.getNama());
System.out.println(
"Layanan: Poli Gigi Umum");
System.out.println(
"Nomor Antrian: " +
DataRS.gigiUmum.size());
}
break;
}
}
}
// =========================
// LIHAT ANTRIAN PASIEN
// =========================
static void lihatAntrianPasien() {
System.out.print("Nama: ");
String nama = in.nextLine();
System.out.print("Kode Pendaftaran: ");
String kode = in.nextLine();
boolean ketemu = false;
// ================= IGD =================
for (Pasien p : DataRS.ruangIGD) {
if (p.getNama().equalsIgnoreCase(nama)
&&
p.getKodePendaftaran().equalsIgnoreCase(kode)) {
System.out.println(
"\nPasien sedang ditangani:");
System.out.println(p);
ketemu = true;
}
}
for (Pasien p : DataRS.antrianIGD) {
if (p.getNama().equalsIgnoreCase(nama)
&&
p.getKodePendaftaran().equalsIgnoreCase(kode)) {
System.out.println(
"\nAntrean IGD saat ini:");
System.out.println(
DataRS.antrianIGD.peek());
ketemu = true;
}
}
// ================= POLI UMUM BPJS =================
for (Pasien p : DataRS.umumBPJS) {
if (p.getNama().equalsIgnoreCase(nama)
&&
p.getKodePendaftaran().equalsIgnoreCase(kode)) {
System.out.println(
"\nAntrean saat ini:");
System.out.println(
DataRS.umumBPJS.peek());
ketemu = true;
}
}
// ================= POLI UMUM UMUM =================
for (Pasien p : DataRS.umumUmum) {
if (p.getNama().equalsIgnoreCase(nama)
&&
p.getKodePendaftaran().equalsIgnoreCase(kode)) {
System.out.println(
"\nAntrean saat ini:");
System.out.println(
DataRS.umumUmum.peek());
ketemu = true;
}
}
// ================= POLI ANAK BPJS =================
for (Pasien p : DataRS.anakBPJS) {
if (p.getNama().equalsIgnoreCase(nama)
&&
p.getKodePendaftaran().equalsIgnoreCase(kode)) {
System.out.println(
"\nAntrean saat ini:");
System.out.println(
DataRS.anakBPJS.peek());
ketemu = true;
}
}
// ================= POLI ANAK UMUM =================
for (Pasien p : DataRS.anakUmum) {
if (p.getNama().equalsIgnoreCase(nama)
&&
p.getKodePendaftaran().equalsIgnoreCase(kode)) {
System.out.println(
"\nAntrean saat ini:");
System.out.println(
DataRS.anakUmum.peek());
ketemu = true;
}
}
// ================= POLI GIGI BPJS =================
for (Pasien p : DataRS.gigiBPJS) {
if (p.getNama().equalsIgnoreCase(nama)
&&
p.getKodePendaftaran().equalsIgnoreCase(kode)) {
System.out.println(
"\nAntrean saat ini:");
System.out.println(
DataRS.gigiBPJS.peek());
ketemu = true;
}
}
// ================= POLI GIGI UMUM =================
for (Pasien p : DataRS.gigiUmum) {
if (p.getNama().equalsIgnoreCase(nama)
&&
p.getKodePendaftaran().equalsIgnoreCase(kode)) {
System.out.println(
"\nAntrean saat ini:");
System.out.println(
DataRS.gigiUmum.peek());
ketemu = true;
}
}
if (!ketemu) {
System.out.println(
"\nData pasien tidak ditemukan.");
}
}
// =========================
// RIWAYAT PASIEN
// =========================
static void riwayatPasien() {
System.out.print(
"Nama: ");
String nama = in.nextLine();
System.out.print(
"Kode Pendaftaran: ");
String kode = in.nextLine();
boolean ketemu = false;
for (Pasien p : DataRS.riwayat) {
if (p.getNama()
.equalsIgnoreCase(nama)
&&
p.getKodePendaftaran()
.equalsIgnoreCase(kode)) {
System.out.println(
"\n" +
p.toRiwayat());
ketemu = true;
}
}
if (!ketemu) {
System.out.println(
"\nData tidak ditemukan.");
}
}
}
