import java.util.Arrays;
import java.io.File;
import java.io.IOException;

public class Driver {
    public static void main(String[] args) throws IOException {
        Polynomial p = new Polynomial();
        System.out.println(p.evaluate(3));
        double[] c1 = { 6, 5 };
        int[] e1 = { 0, 3 };
        Polynomial p1 = new Polynomial(c1, e1);
        double[] c2 = { -2, -9 };
        int[] e2 = { 1, 4 };
        double[] c3 = { -9, -2 };
        int[] e3 = { 4, 1 };
        Polynomial p2 = new Polynomial(c2, e2);
        Polynomial p3 = new Polynomial(c3, e3);
        System.out.println(Arrays.toString(c1));
        System.out.println(Arrays.toString(e1));
        System.out.println(Arrays.toString(c2));
        System.out.println(Arrays.toString(e2));
        Polynomial s = p1.add(p2);
        Polynomial s1 = p1.add(p3);
        System.out.println(Arrays.toString(s.coeffs));
        System.out.println(Arrays.toString(s.exponents));
        System.out.println(Arrays.toString(s1.coeffs));
        System.out.println(Arrays.toString(s1.exponents));
        Polynomial m = p1.multiply(p2);
        System.out.println(Arrays.toString(m.coeffs));
        System.out.println(Arrays.toString(m.exponents));
        System.out.println("s(0.1) = " + s.evaluate(0.1));
        File file = new File("/Users/randyyang/b07lab1/b07lab1/test.txt");
        Polynomial filePoly = new Polynomial(file);
        System.out.println(Arrays.toString(filePoly.coeffs));
        System.out.println(Arrays.toString(filePoly.exponents));
        filePoly.saveToFile("/Users/randyyang/b07lab1/b07lab1/output.txt");

        if (s.hasRoot(1))
            System.out.println("1 is a root of s");
        else
            System.out.println("1 is not a root of s");
    }

}