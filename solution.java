import java.math.BigInteger;
import java.util.*;

public class Solution {

    public static void main(String[] args) {
        String[][] data = {
            {"1", "6", "13444211440455345511"},
            {"2", "15", "aed7015a346d635"},
            {"3", "15", "6aeeb69631c227c"},
            {"4", "16", "e1b5e05623d881f"},
            {"5", "8", "316034514573652620673"},
            {"6", "3", "2122212201122002221120200210011020220200"},
            {"7", "3", "20120221122211000100210021102001201112121"},
            {"8", "6", "20220554335330240002224253"},
            {"9", "12", "45153788322a1255483"},
            {"10", "7", "1101613130313526312514143"}
        };

        int k = 7; 
        processPolynomial(data, k);
    }

    public static void processPolynomial(String[][] data, int k) {
        BigInteger[] x = new BigInteger[k];
        BigInteger[] y = new BigInteger[k];

        for (int i = 0; i < k; i++) {
            x[i] = new BigInteger(data[i][0]);
            int base = Integer.parseInt(data[i][1]);
            y[i] = new BigInteger(data[i][2], base);
        }

        BigInteger constantTerm = solveLagrangeAtZero(x, y, k);
        System.out.println(constantTerm);
    }

    public static BigInteger solveLagrangeAtZero(BigInteger[] x, BigInteger[] y, int k) {
        BigInteger totalSum = BigInteger.ZERO;

        for (int i = 0; i < k; i++) {
            BigInteger numerator = BigInteger.ONE;
            BigInteger denominator = BigInteger.ONE;

            for (int j = 0; j < k; j++) {
                if (i == j) continue;

                numerator = numerator.multiply(x[j].negate());
                denominator = denominator.multiply(x[i].subtract(x[j]));
            }

            BigInteger term = y[i].multiply(numerator).divide(denominator);
            totalSum = totalSum.add(term);
        }

        return totalSum;
    }
}
