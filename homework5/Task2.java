package homework5;

import java.util.Random;
import java.util.Scanner;

public class Task2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Random rand = new Random();
        System.out.println("rand sayi basi: ");
        int randsayibasi=input.nextInt();
        System.out.println("rand sayi siniri: ");
        int randsayisonu=input.nextInt();
        int rand1 = rand.nextInt(randsayibasi, randsayisonu);
        int rand2 = rand.nextInt(randsayibasi, randsayisonu);

        System.out.println("random1: " + rand1);
        System.out.println("random2: " + rand2);
        int max = Math.max(rand1,rand2);
        int min = Math.min(rand1,rand2);
        System.out.println("max sayi : " + max);
        System.out.println("min ssayi: " + min);



    }
}
