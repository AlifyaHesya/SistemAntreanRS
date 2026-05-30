 public class MenuAntrian {
public static void tampilkanSemuaAntrian() {
System.out.println(
"\n=== IGD SEDANG DITANGANI ===");
for (Pasien p : DataRS.ruangIGD) {
System.out.println(p);
}
System.out.println(
"\n=== PRIORITAS IGD ===");
Pasien igd = DataRS.antrianIGD.peek();
if (igd != null) {
System.out.println(
"Pasien prioritas saat ini:");
System.out.println(igd);
} else {
System.out.println(
"Tidak ada antrean.");
}
tampilkanQueue(
"POLI UMUM BPJS",
DataRS.umumBPJS);
tampilkanQueue(
"POLI UMUM UMUM",
DataRS.umumUmum);
tampilkanQueue(
"POLI ANAK BPJS",
DataRS.anakBPJS);
tampilkanQueue(
"POLI ANAK UMUM",
DataRS.anakUmum);
tampilkanQueue(
"POLI GIGI BPJS",
DataRS.gigiBPJS);
tampilkanQueue(
"POLI GIGI UMUM",
DataRS.gigiUmum);
}
static void tampilkanQueue(
String nama,
java.util.Queue<Pasien> q) {
System.out.println(
"\n=== " + nama + " ===");
Pasien pasien = q.peek();
if (pasien != null) {
System.out.println(
"Antrean saat ini:");
System.out.println(pasien);
} else {
System.out.println(
"Tidak ada antrean.");
}
}
}
