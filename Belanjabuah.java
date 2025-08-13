import java.util.Scanner;

class Belanjabuah {
public static void main(String[] args) {
    int kiwi=23, apel =10;
    double hargakiwi =14500, hargaapel=18000;
    double total, bayar, kembalian;

     total = (apel*hargaapel) + (kiwi*hargakiwi);
    System.out.println("Jumlah apel yang dibel: "+kiwi + "dan kiwi"+ kiwi );
    System.out.println("Total pembayaran adalah Rp "+ total);

    Scanner input = new Scanner(System.in);
    System.out.print("Masukan Pembayaran");
    bayar = input.nextDouble();

    kembalian = bayar - total;
    System.out.println("kembalian bu aulia adalah " + kembalian);
    System.out.println(".....Selamat Berbelanja Bu aulia^^.........");
    input.close();
}
    
}