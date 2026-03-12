import java.util.Scanner;
import java.util.Random;

public class cau1 {
    public static void main(String[] args) { 
        Scanner scanner = new Scanner(System.in);
        Random rand = new Random();

        System.out.print("Nhap gia tri ban kinh r: ");
        double r = scanner.nextDouble();

        double x, y, s;
        int count = 0;
        
        for (int i = 0; i < 10000; i++) {
            x = rand.nextDouble() * 2 * r - r;
            y = rand.nextDouble() * 2 * r - r;
            if (x * x + y * y <= r * r) {
                count++;
            }
        }

        s = ((double) count / 10000) * (4 * r * r);

        System.out.println("Dien tich hinh tron ban kinh " + r + " xap xi: " + s);

        scanner.close();
    }
}