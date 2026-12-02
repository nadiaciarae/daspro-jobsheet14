import java.util.Scanner;
public class HitungBalok22 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int p, l, t, L, vol;

        System.out.print("Enter length: ");
        p = input.nextInt();

        System.out.print("Enter width: ");
        l = input.nextInt();

        System.out.print("Enter height: ");
        t = input.nextInt();

        L = p * l;
        System.out.println("\nThe area of the rectangle is " + L);
        vol = p * l * t;
        System.out.println("The volume of the cuboid is " + vol);

        input.close();
    }
}