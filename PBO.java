public class PBO extends Pelajaran {
    public PBO() {
        super("Pemrograman Berorientasi Objek");
    }

    @Override
    public double hitungNilai(double tugas, double uts, double uas) {
        return (tugas * 0.3) + (uts * 0.4) + (uas * 0.3);
    }
}