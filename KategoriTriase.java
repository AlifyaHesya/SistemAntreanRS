public enum KategoriTriase {

    MERAH(1),
    KUNING(2),
    HIJAU(3);

    private int level;

    KategoriTriase(int level) {
        this.level = level;
    }

    public int getLevel() {
        return level;
    }
}
