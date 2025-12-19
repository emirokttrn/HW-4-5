package homework4;

import javax.imageio.ImageTranscoder;
import java.util.Scanner;

public class Task2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("sayi 1: ");
        int sayi1=input.nextInt();

        System.out.println();

        System.out.print("sayi 2: ");
        int sayi2= input.nextInt();
int min = Math.min(sayi2,sayi1);
        int max = Math.max(sayi2,sayi1);
        for (int i =min; i<=max; i++)
        {
            int kok = (int) Math.sqrt(i);

            if((kok*kok==i))
            {
                System.out.println(kok+"i'nin tam integer'i esittir"+i);
            }
        }

    }
}
