public class MPB extends Pelajaran {
    public MPB() {
        super("Manajemen Proses Bisnis");
    }

    @Override
    public double hitungNilai(double tugas, double uts, double uas) {
        return (tugas * 0.25) + (uts * 0.35) + (uas * 0.40);
    }
}