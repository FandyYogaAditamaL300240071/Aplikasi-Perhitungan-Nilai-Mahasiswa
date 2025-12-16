public class BI extends Pelajaran {
    public BI() {
        super("Bahasa Indonesia");
    }

    @Override
    public double hitungNilai(double tugas, double uts, double uas) {
        return (tugas * 0.3) + (uts * 0.3) + (uas * 0.4);
    }
}