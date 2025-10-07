/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package ResponsiUTS;

/**
 *
 * @author Asus
 */

//KELAS PRODUK
abstract class Produk {
    private String namaProduk;
    private int harga;
    
    public Produk(String namaProduk, int harga) {
        this.namaProduk = namaProduk;
        this.harga = harga;
    }
    
    public void setnamaProduk(String namaProduk) {
        this.namaProduk = namaProduk;
    }
    
    public String getnamaProduk() {
        return namaProduk;
    }
    
    public void setharga(int harga) {
        this.harga = harga;
    }
    
    public int getharga() {
        return harga;
    }
    
    public void tampilkanInfo() {
        System.out.println("Nama Produk: " + namaProduk);
        System.out.println("Harga: Rp" + harga);
    }
}

class Elektronik extends Produk {
    int garansi;
    
    public Elektronik(String namaProduk, int harga, int garansi) {
        super(namaProduk, harga);
        this.garansi = garansi;
    }
    
    @Override
    public void tampilkanInfo() {
     super.tampilkanInfo();
     System.out.println("Garansi: " + garansi + " Tahun");
    }
}

class Makanan extends Produk {
    String tanggalKadaluarsa;
    
    public Makanan(String namaProduk, int harga, String tanggalKadaluarsa) {
        super(namaProduk, harga);
        this.tanggalKadaluarsa = tanggalKadaluarsa;
    }
    
    @Override
    public void tampilkanInfo() {
        super.tampilkanInfo();
        System.out.println("Tanggal Kadaluarsa: " + tanggalKadaluarsa);
    }
}



//KELAS PEGAWAI
abstract class Pegawai {
    private String namaPegawai;
    private int gaji;
    
    public Pegawai(String namaPegawai, int gaji) {
        this.namaPegawai = namaPegawai;
        this.gaji = gaji;
    }
    
    public void setnamaPegawai(String namaPegawai) {
        this.namaPegawai = namaPegawai;
    }
    
    public String getnamaPegawai() {
        return namaPegawai;
    }
    
    public void setgaji(int gaji) {
        this.gaji = gaji;
    }
    
    public int getgaji() {
        return gaji;
    }
    
    public void tampilkanInfo() {
        System.out.println("Nama Pegawai: " + namaPegawai);
        System.out.println("Gaji: Rp" + gaji);
    }
}

class PegawaiTetap extends Pegawai {
    int tunjangan;
    
    public PegawaiTetap(String namaPegawai, int gaji, int tunjangan) {
        super(namaPegawai, gaji);
        this.tunjangan = tunjangan;
    }
    
    @Override
    public void tampilkanInfo() {
     super.tampilkanInfo();
     System.out.println("Tunjangan: Rp" + tunjangan);
    }
}

class PegawaiKontrak extends Pegawai {
    int lamaKontrak;
    
    public PegawaiKontrak(String namaPegawai, int gaji, int lamaKontrak) {
        super(namaPegawai, gaji);
        this.lamaKontrak = lamaKontrak;
    }
    
    @Override
    public void tampilkanInfo() {
        super.tampilkanInfo();
        System.out.println("Lama Kontrak: " + lamaKontrak + " bulan");
    }
}