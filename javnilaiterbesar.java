import java.util.Scanner;

public class javnilaiterbesar {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int a, b, c, terbesar;

        System.out.print("Masukkan bilangan pertama: ");
        a = input.nextInt();

        System.out.print("Masukkan bilangan kedua: ");
        b = input.nextInt();

        System.out.print("Masukkan bilangan ketiga: ");
        c = input.nextInt();

        terbesar = a;

        if (b > terbesar) {
            terbesar = b;
        }
        if (c > terbesar) {
            terbesar = c;
        }

        System.out.println("Nilai terbesar adalah: " + terbesar);
    }
}