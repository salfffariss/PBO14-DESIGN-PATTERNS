package strategy;

import java.util.Arrays;
import java.util.List;

interface StrategiExport {
    void export(String judul, List<String> data);
}

class ExportPdf implements StrategiExport {
    public void export(String judul, List<String> data) {
        System.out.println("[PDF] " + judul + ".pdf (" + data.size() + " baris)");
    }
}

class ExportExcel implements StrategiExport {
    public void export(String judul, List<String> data) {
        System.out.println("[Excel] " + judul + ".xlsx (" + data.size() + " baris)");
    }
}

class ExportCsv implements StrategiExport {
    public void export(String judul, List<String> data) {
        System.out.println("[CSV] " + judul + ".csv -> " + String.join(", ", data));
    }
}

class LaporanInventaris {
    private StrategiExport strategi;

    public void setStrategi(StrategiExport strategi) { this.strategi = strategi; }

    public void cetak(String judul, List<String> data) {
        strategi.export(judul, data);
    }
}

public class Main {
    public static void main(String[] args) {
        List<String> alat = Arrays.asList("INV0030 Kunci Pas", "INV0031 Jangka Sorong", "INV0040 Gerinda");
        LaporanInventaris laporan = new LaporanInventaris();

        laporan.setStrategi(new ExportPdf());
        laporan.cetak("Rekap_Lab", alat);
        laporan.setStrategi(new ExportExcel());
        laporan.cetak("Rekap_Lab", alat);
        laporan.setStrategi(new ExportCsv());
        laporan.cetak("Rekap_Lab", alat);
    }
}
