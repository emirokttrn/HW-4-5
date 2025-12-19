package homework4;

public class Task6 {
    public static void main(String[] args) {
        int i,j,k;
        for (i=1; i<10; i++) {
            for(j=i; j<10;j++) {
                System.out.print(" ");
            }
            for (k=1; k<=i; k++) {
                System.out.print(i);
                System.out.print(" ");
            }
            System.out.println(" ");
        }
    }
}
