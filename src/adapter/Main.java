package adapter;

class DataMahasiswa {
    private String nim, nama, kelas;

    public DataMahasiswa(String nim, String nama, String kelas) {
        this.nim = nim; this.nama = nama; this.kelas = kelas;
    }

    public String toString() { return nim + " | " + nama + " | " + kelas; }
}

interface LayananMahasiswa {
    DataMahasiswa cariMahasiswa(String nim);
}

class SiakadKampusAPI {
    public String fetchRecord(int kodeKampus, String nim) {
        if ("2304101001".equals(nim)) return "2304101001;Raka Pratama;2A D3 Mesin";
        if ("251511030".equals(nim)) return "251511030;Salman Alfarisi Firdaus;2A D3 TI";
        return nim + ";Tidak Ditemukan;-";
    }
}

class SiakadAdapter implements LayananMahasiswa {
    private static final int KODE_POLBAN = 401;
    private SiakadKampusAPI api;

    public SiakadAdapter(SiakadKampusAPI api) { this.api = api; }

    public DataMahasiswa cariMahasiswa(String nim) {
        String[] data = api.fetchRecord(KODE_POLBAN, nim).split(";");
        return new DataMahasiswa(data[0], data[1], data[2]);
    }
}

public class Main {
    public static void main(String[] args) {
        LayananMahasiswa layanan = new SiakadAdapter(new SiakadKampusAPI());
        System.out.println("Form Peminjaman 1: " + layanan.cariMahasiswa("2304101001"));
        System.out.println("Form Peminjaman 2: " + layanan.cariMahasiswa("251511030"));
    }
}
