import java.math.BigDecimal;

public class Produk {

    private int id;
    private String kodeProduk;
    private String namaProduk;
    private BigDecimal harga;
    private String warna;
    private String ukuran;

    public Produk(String kodeProduk, String namaProduk,
                  BigDecimal harga, String warna, String ukuran) {

        this.kodeProduk = kodeProduk;
        this.namaProduk = namaProduk;
        this.harga = harga;
        this.warna = warna;
        this.ukuran = ukuran;
    }

    public Produk(int id, String kodeProduk, String namaProduk,
                  BigDecimal harga, String warna, String ukuran) {

        this.id = id;
        this.kodeProduk = kodeProduk;
        this.namaProduk = namaProduk;
        this.harga = harga;
        this.warna = warna;
        this.ukuran = ukuran;
    }

    public int getId() {
        return id;
    }

    public String getKodeProduk() {
        return kodeProduk;
    }

    public String getNamaProduk() {
        return namaProduk;
    }

    public BigDecimal getHarga() {
        return harga;
    }

    public String getWarna() {
        return warna;
    }

    public String getUkuran() {
        return ukuran;
    }
}
