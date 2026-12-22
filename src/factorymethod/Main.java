package factorymethod;

interface Peminjaman {
    String getJenis();
    String getAturan();
}

class PeminjamanPraktikum implements Peminjaman {
    public String getJenis() { return "Praktikum di Lab"; }
    public String getAturan() { return "Izin PLP, maks 4 jam"; }
}

class PeminjamanLuarLab implements Peminjaman {
    public String getJenis() { return "Peminjaman Keluar Lab"; }
    public String getAturan() { return "Izin PLP & Kalab, maks 3 hari"; }
}

abstract class PeminjamanFactory {
    public abstract Peminjaman buatPeminjaman();

    public void proses(String kode, String peminjam) {
        Peminjaman p = buatPeminjaman();
        System.out.println(kode + " | " + peminjam + " -> " + p.getJenis() + " (" + p.getAturan() + ")");
    }
}

class PraktikumFactory extends PeminjamanFactory {
    public Peminjaman buatPeminjaman() { return new PeminjamanPraktikum(); }
}

class LuarLabFactory extends PeminjamanFactory {
    public Peminjaman buatPeminjaman() { return new PeminjamanLuarLab(); }
}

public class Main {
    public static void main(String[] args) {
        PeminjamanFactory f1 = new PraktikumFactory();
        PeminjamanFactory f2 = new LuarLabFactory();
        f1.proses("LN-2026-011", "Raka Pratama (2A Mesin)");
        f2.proses("LN-2026-012", "Ir. Hendra Wijaya (Dosen)");
    }
}
