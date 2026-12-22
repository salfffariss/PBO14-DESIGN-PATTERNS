package composite;

import java.util.ArrayList;
import java.util.List;

interface KomponenLokasi {
    int hitungAlat();
    void tampilkan(String indent);
}

class UnitAlat implements KomponenLokasi {
    private String nama;

    public UnitAlat(String nama) { this.nama = nama; }
    public int hitungAlat() { return 1; }
    public void tampilkan(String indent) { System.out.println(indent + "- " + nama); }
}

class WadahLokasi implements KomponenLokasi {
    private String nama;
    private List<KomponenLokasi> daftarIsi = new ArrayList<>();

    public WadahLokasi(String nama) { this.nama = nama; }
    public void tambah(KomponenLokasi k) { daftarIsi.add(k); }

    public int hitungAlat() {
        int total = 0;
        for (KomponenLokasi k : daftarIsi) total += k.hitungAlat();
        return total;
    }

    public void tampilkan(String indent) {
        System.out.println(indent + "+ " + nama + " (" + hitungAlat() + " unit)");
        for (KomponenLokasi k : daftarIsi) k.tampilkan(indent + "  ");
    }
}

public class Main {
    public static void main(String[] args) {
        WadahLokasi area = new WadahLokasi("Area Bengkel A");
        WadahLokasi lemari = new WadahLokasi("Lemari Alat Ukur 1");
        WadahLokasi rak = new WadahLokasi("Rak A");

        rak.tambah(new UnitAlat("INV0030 - Kunci Pas 19 mm"));
        rak.tambah(new UnitAlat("INV0031 - Jangka Sorong"));
        lemari.tambah(rak);
        lemari.tambah(new UnitAlat("INV0040 - Mesin Gerinda"));
        area.tambah(lemari);
        area.tambah(new UnitAlat("INV0001 - Mesin Bubut CNC"));

        area.tampilkan("");
        System.out.println("Total alat di Area Bengkel A: " + area.hitungAlat() + " unit");
    }
}
