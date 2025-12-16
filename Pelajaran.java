public abstract class Pelajaran {
    protected String nama;

    public Pelajaran(String nama) {
        this.nama = nama;
    }

    public String getNama() {
        return nama;
    }

    public abstract double hitungNilai(double tugas, double uts, double uas);
}
