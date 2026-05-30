public class Pasien
implements Comparable<Pasien> {
private static int cnt = 1;
private int nomor;
private String kodePendaftaran;
private String tanggal;
private String keluhan;
private String nama;
private JenisPasien jenisPasien;
private JenisPoli jenisPoli;
// khusus IGD prioritas
private PenyakitIGD penyakit;
private KategoriTriase triase;
// =====================================
// CONSTRUCTOR POLI BIASA
// =====================================
public Pasien(
String nama,
String tanggal,
String keluhan,
JenisPasien jenisPasien,
JenisPoli jenisPoli) {
this.nomor = cnt++;
this.kodePendaftaran = "REG" + nomor;
this.nama = nama;
this.tanggal = tanggal;
this.keluhan = keluhan;
this.jenisPasien = jenisPasien;
this.jenisPoli = jenisPoli;
}
// =====================================
// CONSTRUCTOR IGD LANGSUNG MASUK
// (IGD belum penuh)
// =====================================
public Pasien(
String nama,
String tanggal,
JenisPasien jenisPasien) {
this.nomor = cnt++;
this.kodePendaftaran = "REG" + nomor;
this.nama = nama;
this.tanggal = tanggal;
this.jenisPasien = jenisPasien;
this.jenisPoli = JenisPoli.IGD;
}
// =====================================
// CONSTRUCTOR IGD PRIORITAS
// (IGD penuh)
// =====================================
public Pasien(
String nama,
String tanggal,
JenisPasien jenisPasien,
PenyakitIGD penyakit) {
this.nomor = cnt++;
this.kodePendaftaran = "REG" + nomor;
this.nama = nama;
this.tanggal = tanggal;
this.jenisPasien = jenisPasien;
this.jenisPoli = JenisPoli.IGD;
this.penyakit = penyakit;
this.triase = penyakit.getTriase();
}
// =====================================
// GETTER
// =====================================
public int getNomor() {
return nomor;
}
public String getKodePendaftaran() {
return kodePendaftaran;
}
public String getTanggal() {
return tanggal;
}
public String getKeluhan() {
return keluhan;
}
public String getNama() {
return nama;
}
public JenisPasien getJenisPasien() {
return jenisPasien;
}
public JenisPoli getJenisPoli() {
return jenisPoli;
}
public PenyakitIGD getPenyakit() {
return penyakit;
}
public KategoriTriase getTriase() {
return triase;
}
// =====================================
// PRIORITY QUEUE
// MERAH -> KUNING -> HIJAU
// =====================================
@Override
public int compareTo(Pasien p) {
return Integer.compare(
this.triase.getLevel(),
p.triase.getLevel());
}
// =====================================
// OUTPUT RIWAYAT
// =====================================
public String toRiwayat() {
if (jenisPoli == JenisPoli.IGD) {
return kodePendaftaran +
" | " +
nama +
" | IGD | " +
tanggal;
}
return kodePendaftaran +
" | " +
nama +
" | Poli " +
jenisPoli +
" | " +
tanggal +
" | " +
keluhan;
}
// =====================================
// OUTPUT DATA
// =====================================
@Override
public String toString() {
// khusus IGD
if (jenisPoli == JenisPoli.IGD) {
// jika pasien prioritas
if (penyakit != null) {
return nomor + " - " +
nama +
" | IGD | " +
penyakit.getNama();
}
// jika langsung masuk ruang IGD
return nomor + " - " +
nama +
" | IGD";
}
// poli biasa
return nomor + " - " +
nama +
" | " +
jenisPoli +
" | " +
jenisPasien;
}
}
