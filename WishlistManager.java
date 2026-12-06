import java.io.*;
import java.util.*;

public class WishlistManager {
    private List<Wishlist> daftar = new ArrayList<>();

    public List<Wishlist> getDaftar() { return daftar; }

    public void tambah(Wishlist w) {
        daftar.add(w);
        urutkanBerdasarkanHarga();
    }

    public void update(int index, Wishlist baru) throws WishlistException {
        if (index < 0 || index >= daftar.size()) {
            throw new WishlistException("Index data tidak ditemukan.");
        }
        daftar.set(index, baru);
        urutkanBerdasarkanHarga();
    }

    public void hapus(int index) throws WishlistException {
        if (index < 0 || index >= daftar.size()) {
            throw new WishlistException("Index data tidak ditemukan.");
        }
        daftar.remove(index);
    }

    public void urutkanBerdasarkanHarga() {
        Collections.sort(daftar, Comparator.comparingDouble(Wishlist::getHarga));
    }

    public List<Wishlist> saranSesuaiBudget(double budget) {
        List<Wishlist> saran = new ArrayList<>();
        for (Wishlist w : daftar) {
            if (w.getHarga() <= budget) {
                saran.add(w);
            }
        }
        Collections.sort(saran, Comparator.comparingDouble(Wishlist::getHarga));
        return saran;
    }

    public void simpanKeCsv(String path) throws IOException {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(path))) {
            bw.write("nama,harga");
            bw.newLine();
            for (Wishlist w : daftar) {
                bw.write(w.toCsvLine());
                bw.newLine();
            }
        }
    }

    public void muatDariCsv(String path) throws IOException, WishlistException {
        List<Wishlist> hasil = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(path))) {
            String baris;
            boolean baris1 = true;
            while ((baris = br.readLine()) != null) {
                if (baris1) { baris1 = false; continue; } 
                if (baris.trim().isEmpty()) continue;
                hasil.add(Wishlist.fromCsvLine(baris));
            }
        }
        daftar = hasil;
        urutkanBerdasarkanHarga();
    }
}
