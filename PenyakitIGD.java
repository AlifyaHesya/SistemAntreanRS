public enum PenyakitIGD {

    // MERAH
    HENTI_JANTUNG(
            "Henti jantung",
            KategoriTriase.MERAH),

    HENTI_NAPAS(
            "Henti napas",
            KategoriTriase.MERAH),

    SERANGAN_JANTUNG(
            "Serangan jantung akut",
            KategoriTriase.MERAH),

    SUMBATAN_NAPAS(
            "Sumbatan total jalan napas / tersedak",
            KategoriTriase.MERAH),

    SYOK_ANAFILAKTIK(
            "Syok anafilaktik akibat alergi berat",
            KategoriTriase.MERAH),

    KEJANG(
            "Kejang menyeluruh berlangsung",
            KategoriTriase.MERAH),

    KOMA(
            "Koma / penurunan kesadaran berat",
            KategoriTriase.MERAH),

    PERDARAHAN_BESAR(
            "Perdarahan arteri besar",
            KategoriTriase.MERAH),

    LUKA_BAKAR(
            "Luka bakar luas >30%",
            KategoriTriase.MERAH),

    // KUNING
    STROKE(
            "Stroke akut",
            KategoriTriase.KUNING),

    PATAH_TULANG_TERBUKA(
            "Patah tulang terbuka",
            KategoriTriase.KUNING),

    KRISIS_HIPERTENSI(
            "Krisis hipertensi",
            KategoriTriase.KUNING),

    NYERI_PERUT(
            "Nyeri perut hebat",
            KategoriTriase.KUNING),

    DEHIDRASI(
            "Dehidrasi berat anak",
            KategoriTriase.KUNING),

    MUNTAH_DARAH(
            "Muntah darah / BAB hitam",
            KategoriTriase.KUNING),

    OVERDOSIS(
            "Overdosis / keracunan",
            KategoriTriase.KUNING),

    // HIJAU
    LUKA_ROBEK(
            "Luka robek kecil",
            KategoriTriase.HIJAU),

    LUKA_LECET(
            "Luka lecet luas",
            KategoriTriase.HIJAU),

    KESELEO(
            "Keseleo berat",
            KategoriTriase.HIJAU),

    PATAH_TERTUTUP(
            "Patah tulang tertutup",
            KategoriTriase.HIJAU);

    private String nama;
    private KategoriTriase triase;

    PenyakitIGD(
            String nama,
            KategoriTriase triase) {
        this.nama = nama;
        this.triase = triase;
    }

    public String getNama() {
        return nama;
    }

    public KategoriTriase getTriase() {
        return triase;
    }
}
