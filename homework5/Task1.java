package homework5;

import java.util.Random;
import java.util.Scanner;

public class Task1 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Random rand = new Random();
        System.out.println("rand sayi basi: ");
        int randsayibasi=input.nextInt();
        System.out.println("rand sayi siniri: ");
        int randsayisonu=input.nextInt();

        System.out.println("kac adet olacak: ");
        int adetsayisi=input.nextInt();
        int toplama=0;
        for (int i=0; i<adetsayisi; i++){
            int randomsayi=rand.nextInt(randsayibasi,randsayisonu);
            System.out.println("random sayi: "+ randomsayi);
            toplama+=randomsayi;
        }
        System.out.println(toplama);


    }
}
