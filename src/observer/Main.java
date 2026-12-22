package observer;

import java.util.ArrayList;
import java.util.List;

interface PengamatRusak {
    void onAlatRusak(String kodeAlat, String ket);
}

class RiwayatObserver implements PengamatRusak {
    public void onAlatRusak(String kodeAlat, String ket) {
        System.out.println("  -> [Riwayat] Catat rusak: " + kodeAlat + " (" + ket + ")");
    }
}

class StokObserver implements PengamatRusak {
    public void onAlatRusak(String kodeAlat, String ket) {
        System.out.println("  -> [StokUnit] Status " + kodeAlat + " diubah menjadi Rusak");
    }
}

class KalabObserver implements PengamatRusak {
    public void onAlatRusak(String kodeAlat, String ket) {
        System.out.println("  -> [NotifKalab] Tiket kerusakan dikirim untuk " + kodeAlat);
    }
}

class PengembalianAlat {
    private List<PengamatRusak> pengamat = new ArrayList<>();

    public void attach(PengamatRusak p) { pengamat.add(p); }
    public void detach(PengamatRusak p) { pengamat.remove(p); }

    public void laporRusak(String kodeAlat, String ket) {
        System.out.println("[Pengembalian] Alat " + kodeAlat + " rusak: " + ket);
        for (PengamatRusak p : pengamat) p.onAlatRusak(kodeAlat, ket);
    }
}

public class Main {
    public static void main(String[] args) {
        PengembalianAlat trx = new PengembalianAlat();
        PengamatRusak kalab = new KalabObserver();
        trx.attach(new RiwayatObserver());
        trx.attach(new StokObserver());
        trx.attach(kalab);

        trx.laporRusak("INV0030", "Rahang kunci pas retak");
        trx.detach(kalab);
        trx.laporRusak("INV0031", "Baterai jangka sorong habis");
    }
}
