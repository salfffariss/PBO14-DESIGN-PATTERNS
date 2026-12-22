package singleton;

class DatabaseLab {
    private static DatabaseLab instance;
    private String labAktif = "Lab Permesinan";

    private DatabaseLab() {}

    public static synchronized DatabaseLab getInstance() {
        if (instance == null) {
            instance = new DatabaseLab();
        }
        return instance;
    }

    public String getLabAktif() { return labAktif; }
    public void setLabAktif(String labAktif) { this.labAktif = labAktif; }
}

public class Main {
    public static void main(String[] args) {
        DatabaseLab dbInventaris = DatabaseLab.getInstance();
        DatabaseLab dbPeminjaman = DatabaseLab.getInstance();
        DatabaseLab dbLaporan = DatabaseLab.getInstance();

        System.out.println("Instance sama? " + (dbInventaris == dbPeminjaman && dbPeminjaman == dbLaporan));
        System.out.println("Lab aktif awal       : " + dbPeminjaman.getLabAktif());
        dbInventaris.setLabAktif("Lab CNC & Metrologi");
        System.out.println("Lab aktif (Pinjam)   : " + dbPeminjaman.getLabAktif());
        System.out.println("Lab aktif (Laporan)  : " + dbLaporan.getLabAktif());
    }
}
