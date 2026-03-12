import java.util.Scanner;
import java.util.Random;

public class cau2 {
    public static void main(String[] args) { 
        Scanner scanner = new Scanner(System.in);
        Random rand = new Random();

        double x, y, s;
        int count = 0;
        
        for (int i = 0; i < 10000; i++) {
            x = -1 + rand.nextDouble() * 2;
            y = -1 + rand.nextDouble() * 2;
            if (x * x + y * y <= 1) {
                count++;
            }
        }

        s = ((double) count / 10000) * 4;

        System.out.println("Gia tri cua PI xap xi: " + s);

        scanner.close();
    }
}