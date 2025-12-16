public class IMK extends Pelajaran {
    public IMK() {
        super("Interaksi Manusia Komputer");
    }

    @Override
    public double hitungNilai(double tugas, double uts, double uas) {
        return (tugas * 0.4) + (uts * 0.2) + (uas * 0.4);
    }
}