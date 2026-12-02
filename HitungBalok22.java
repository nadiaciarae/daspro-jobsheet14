import java.util.Scanner;
public class HitungBalok22 {
    static int hitungLuas(int pjg, int lb) {
        int Luas = pjg * lb;
        return Luas;
    }

    static int hitungVolume(int tinggi, int a, int b) {
        int volume = hitungLuas(a, b) * tinggi;
        return volume;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int p, l, t, L, vol;

        System.out.print("Enter length: ");
        p = input.nextInt();

        System.out.print("Enter width: ");
        l = input.nextInt();

        System.out.print("Enter height: ");
        t = input.nextInt();

        L = hitungLuas(p, l);
        System.out.println("\nThe area of the rectangle is " + L);

        vol = hitungVolume(t, p, l);
        System.out.println("The volume of the cuboid is " + vol);

        input.close();
    }
}