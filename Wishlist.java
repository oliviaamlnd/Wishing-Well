public class Wishlist {
    private String nama;
    private double harga;

    public Wishlist(String nama, double harga) {
        this.nama = nama;
        this.harga = harga;
    }

    public String getNama() { return nama; }
    public double getHarga() { return harga; }

    public void setNama(String nama) { this.nama = nama; }
    public void setHarga(double harga) { this.harga = harga; }

    public String toCsvLine() {
        return String.join(",", nama, String.valueOf(harga));
    }

    public static Wishlist fromCsvLine(String line) throws WishlistException {
        String[] bagian = line.split(",");
        if (bagian.length < 2) {
            throw new WishlistException("Format baris CSV tidak lengkap: " + line);
        }
        try {
            String nama = bagian[0].trim();
            double harga = Double.parseDouble(bagian[1].trim());
            if (nama.isEmpty()) {
                throw new WishlistException("Nama item tidak boleh kosong.");
            }
            return new Wishlist(nama, harga);
        } catch (NumberFormatException e) {
            throw new WishlistException("Harga tidak valid pada baris: " + line);
        }
    }
}
