import java.sql.SQLOutput;

public class Fractals2 {
    public static double paint(double size, int count) {
        if (count == 0)
            return size * size;
        double nextSize = size * 3.0 / 4.0;

        return size * size + (paint(nextSize, count - 1));
    }

    public static double paintFormula(double size, int count) {
        return (16.0 * size * size/ 7.0)
                * (1 - Math.pow(9.0 / 16.0, count + 1));
    }

    public static void main(String[] args) {

        double s = 300;

        System.out.printf(
                "%-5s| %-15s| %-15s| %-15s%n",
                "n", "paint", "paintFormula", "F(n)/S²"
        );

        for (int n = 0; n <= 20; n++) {
            double recursive = paint(s, n);
            double formula = paintFormula(s, n);

            System.out.printf(
                    "%-5s| %-15.4f| %-15.4f| %-15.6f%n",
                    n, recursive, formula, recursive/(s*s)
            );

        }
    }
}
