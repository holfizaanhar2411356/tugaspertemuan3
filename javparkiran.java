import java.util.Scanner;

public class javparkiran {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int jamMasuk, jamKeluar, lamaParkir;
        int tarif;

        System.out.print("Jam Masuk : ");
        jamMasuk = input.nextInt();

        System.out.print("Jam Keluar: ");
        jamKeluar = input.nextInt();

        if (jamKeluar >= jamMasuk) {
            lamaParkir = jamKeluar - jamMasuk;
        } else {
            lamaParkir = (24 - jamMasuk) + jamKeluar;
        }

        if (lamaParkir <= 2) {
            tarif = 1500;
        } else {
            tarif = 1500 + (lamaParkir - 2) * 1000;
        }

        System.out.println("Lama Parkir : " + lamaParkir + " jam");
        System.out.println("Tarif Parkir: Rp " + tarif);
    }
}