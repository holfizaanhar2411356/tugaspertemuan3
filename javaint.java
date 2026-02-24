import java.util.Scanner;

public class javaint {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int a, b, c;

        System.out.print("Masukkan bilangan pertama: ");
        a = input.nextInt();

        System.out.print("Masukkan bilangan kedua: ");
        b = input.nextInt();

        System.out.print("Masukkan bilangan ketiga: ");
        c = input.nextInt();

        cekRibuan(a);
        cekRibuan(b);
        cekRibuan(c);
    }

    static void cekRibuan(int x) {
        if (x >= 1000 && x <= 9999) {
            System.out.println(x + " adalah bilangan ribuan");
        } else {
            System.out.println(x + " bukan bilangan ribuan");
        }
    }
}