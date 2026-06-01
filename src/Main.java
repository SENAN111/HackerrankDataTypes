import java.math.BigDecimal;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        BigDecimal BYTE_MIN  = new BigDecimal("-128");
        BigDecimal BYTE_MAX  = new BigDecimal("127");
        BigDecimal SHORT_MIN = new BigDecimal("-32768");
        BigDecimal SHORT_MAX = new BigDecimal("32767");
        BigDecimal INT_MIN   = new BigDecimal("-2147483648");
        BigDecimal INT_MAX   = new BigDecimal("2147483647");
        BigDecimal LONG_MIN  = new BigDecimal("-9223372036854775808");
        BigDecimal LONG_MAX  = new BigDecimal("9223372036854775807");

        for (int i = 0; i < n; i++) {
            BigDecimal x = sc.nextBigDecimal();
            boolean fitted = false;

            if (x.compareTo(BYTE_MIN) >= 0 && x.compareTo(BYTE_MAX) <= 0) {
                if (!fitted) {
                    System.out.println(x + " can be fitted in:");
                    fitted = true;
                }
                System.out.println("* byte");
            }
            if (x.compareTo(SHORT_MIN) >= 0 && x.compareTo(SHORT_MAX) <= 0) {
                if (!fitted) {
                    System.out.println(x + " can be fitted in:");
                    fitted = true;
                }
                System.out.println("* short");
            }
            if (x.compareTo(INT_MIN) >= 0 && x.compareTo(INT_MAX) <= 0) {
                if (!fitted) {
                    System.out.println(x + " can be fitted in:");
                    fitted = true;
                }
                System.out.println("* int");
            }
            if (x.compareTo(LONG_MIN) >= 0 && x.compareTo(LONG_MAX) <= 0) {
                if (!fitted) {
                    System.out.println(x + " can be fitted in:");
                    fitted = true;
                }
                System.out.println("* long");
            }

            if (!fitted) {
                System.out.println(x + " can't be fitted anywhere.");
            }
        }
    }
}