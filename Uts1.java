import java.util.Scanner;
public class Uts1 {

    public static void main(String[] args) {
    Scanner input = new Scanner(System.in);

    System.out.println("Masukkan jumlah proyek");
    int jumlahProyek = input.nextInt();
    System.out.println("Masukkan tarif per proyek");
    double tarifPerProyek = input.nextDouble();
    System.out.println("Masukkan bonus revisi");
    double bonusRevisi = input.nextDouble();
    System.out.println("Masukkan biaya langganan aplikasi desain");
    double biayaLangganan = input.nextDouble();
    System.out.println("Masukkan biaya internet");
    double biayaInternet = input.nextDouble();

    double pendapatanKotor = jumlahProyek * tarifPerProyek;

    double potongan = pendapatanKotor * 0.12;
    double setelahPotongan = pendapatanKotor - potongan;

    double biayaOperasional = biayaLangganan + biayaInternet;
    double pendapatanBersih = setelahPotongan - biayaOperasional + bonusRevisi;

    System.out.println(" Pendapatan kotor = Rp " + pendapatanKotor);
    System.out.println(" Potongan 12% = Rp " + potongan);
    System.out.println(" Setelah dipotong = Rp" + setelahPotongan);
    System.out.println(" Biaya operasional = Rp" + biayaOperasional);
    System.out.println(" Bonus revisi = Rp" + bonusRevisi);
    System.out.println(" Pendapatan bersih bulanan = Rp" + pendapatanBersih);
        
    input.close();

   }
}