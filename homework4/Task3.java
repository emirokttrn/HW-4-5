package homework4;

import java.util.Scanner;

public class Task3 {
    public static void main(String[] args) {
        int ebob = 1;
        Scanner input = new Scanner(System.in);
        System.out.println("sayi 1");
        int sayi1 = input.nextInt();
        System.out.println("sayi 2");
        int sayi2 = input.nextInt();

        for (int i = 1; i <= Math.min(sayi1,sayi2); i++) {
            if (sayi1 % i == 0 && sayi2 % i == 0) {
                ebob *= i;
            }
        }
        System.out.println("ebob;'u");
        System.out.println(ebob);
        System.out.println("-----------------------------");
        int ekok = (sayi1 * sayi2) / ebob;
        System.out.println("ekok'u");
        System.out.println(ekok);
    }
}

