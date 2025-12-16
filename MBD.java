public class MBD extends Pelajaran {
    public MBD() {
        super("Manajemen Basis Data");
    }

    @Override
    public double hitungNilai(double tugas, double uts, double uas) {
        return (tugas * 0.2) + (uts * 0.3) + (uas * 0.5);
    }
}