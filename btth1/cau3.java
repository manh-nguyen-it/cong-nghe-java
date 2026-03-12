import java.util.*;

class Point {
    double x, y;

    Point(double x, double y) {
        this.x = x;
        this.y = y;
    }
}

public class cau3 {

    static double position(Point A, Point B, Point P) {
        return (B.x - A.x) * (P.y - A.y) - (B.y - A.y) * (P.x - A.x);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        Point[] p = new Point[n];

        for (int i = 0; i < n; i++) {
            double x = sc.nextDouble();
            double y = sc.nextDouble();
            p[i] = new Point(x, y);
        }

        Set<Integer> hullPoints = new LinkedHashSet<>();

        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {

                int pos = 0, neg = 0;

                for (int k = 0; k < n; k++) {
                    if (k == i || k == j) continue;

                    double val = position(p[i], p[j], p[k]);

                    if (val > 0) pos++;
                    if (val < 0) neg++;
                }

                if (pos == 0 || neg == 0) {
                    hullPoints.add(i);
                    hullPoints.add(j);
                }
            }
        }
        System.out.println("\nOutput: ");
        for (int idx : hullPoints) {
            System.out.println(p[idx].x  + " " + p[idx].y);
        }

        sc.close();
    }
}