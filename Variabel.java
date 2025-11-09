import java.util.Scanner;

public class Variabel {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Assalamualaikum!");
        System.out.println("Izinkan saya memperkenalkan diri");

        System.out.print("Nama Lengkap          : ");
        String nama = input.nextLine();

        System.out.print("Tempat & Tanggal Lahir: ");
        String TTl = input.nextLine();

        System.out.print("Jenis Kelamin         :");
        String Jenis = input.nextLine();

        System.out.print("Alamat Lengkap        :");
        String alamat = input.nextLine();

        System.out.print("No HP                 :");
        String no = input.nextLine();

        System.out.print("Penghasilan Sebulan   :");
        String penghasilan = input.nextLine();

        System.out.println("\n===== DATA DIRI =====");
        System.out.println("Nama Lengkap           : " + nama);
        System.out.println("Tempat & Tanggal Lahir : " + TTl);
        System.out.println("Jenis Kelamin          : " + Jenis);
        System.out.println("Alamat Lengkap         : " + alamat);
        System.out.println("No HP                  : " + no);
        System.out.println("Penghasilan Sebulan    : " + penghasilan);


        input.close();

    }
}