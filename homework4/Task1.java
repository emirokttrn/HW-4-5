package homework4;

import java.util.Scanner;

public class Task1 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("sayi 1: ");
        int sayi1=input.nextInt();

        System.out.println();

        System.out.print("sayi 2: ");
        int sayi2= input.nextInt();

        int min=Math.min(sayi2,sayi1);
        int max=Math.max(sayi1,sayi2);
        for(int i=min; i<=max; i++){
            System.out.println(i+"'nin kupu "+Math.pow(i,3));
        }

    }
}
