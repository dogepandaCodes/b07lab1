import java.io.File;
import java.util.Scanner;
import java.io.FileWriter;
import java.io.IOException;

class Polynomial {
    double[] coeffs;
    int[] exponents;

    public Polynomial(double[] c, int[] e) {
        exponents = e;
        coeffs = c;
    }

    public Polynomial() {
        coeffs = new double[0];
        exponents = new int[0];
    }

    public Polynomial(File file) throws IOException {
        Scanner scanner = new Scanner(file);
        String line = scanner.nextLine();
        scanner.close();

        if (line == null || line.length() == 0) {
            coeffs = new double[0];
            exponents = new int[0];
        }
        String[] part = line.split("(?=[+-])|(?<=[+-])");
        double[] coeffs = new double[line.split("\\+|\\-").length];
        int[] exponents = new int[line.split("\\+|\\-").length];
        int sign = 1;
        int index = 0;

        for (int i = 0; i < part.length; i++) {
            if (part[i].equals("+")) {
                sign = 1;
            } else if (part[i].equals("-")) {
                sign = -1;
            } else if (part[i].contains("x")) {
                int xIDX = part[i].indexOf("x");
                if (xIDX == 0 && part[i].length() == 1) {
                    coeffs[index] = 1.0 * sign;
                    exponents[index] = 1;
                    index++;
                } else if (xIDX == 0) {
                    coeffs[index] = 1.0 * sign;
                    exponents[index] = Integer.parseInt(part[i].substring(xIDX + 1, part[i].length()));
                    index++;
                } else if (xIDX == part[i].length() - 1) {
                    coeffs[index] = Double.parseDouble(part[i].substring(0, xIDX)) * sign;
                    exponents[index] = 1;
                    index++;
                } else {
                    coeffs[index] = Double.parseDouble(part[i].substring(0, xIDX)) * sign;
                    exponents[index] = Integer.parseInt(part[i].substring(xIDX + 1, part[i].length()));
                    index++;
                }
            } else {
                coeffs[index] = Double.parseDouble(part[i]) * sign;
                exponents[index] = 0;
                index++;
            }
        }
        this.coeffs = coeffs;
        this.exponents = exponents;
    }

    public String setCoeffs(double[] c, int[] e) {
        String poly = "";
        for (int i = 0; i < c.length; i++) {
            if (i == 0) {
                poly += c[i];
            } else if (c[i] > 0) {
                poly += " + " + c[i] + "x^" + e[i];
            } else if (c[i] < 0) {
                poly += " - " + -c[i] + "x^" + e[i];
            } else {
                continue;
            }
        }
        return poly;
    }

    public Polynomial sorted() {
        double[] newCoeffs = this.coeffs.clone();
        int[] newExponents = this.exponents.clone();
        for (int i = 0; i < newExponents.length - 1; i++) {
            for (int j = i + 1; j < newExponents.length; j++) {
                if (newExponents[j] < newExponents[i]) {
                    int tempE = newExponents[j];
                    double tempC = newCoeffs[j];
                    newExponents[j] = newExponents[i];
                    newCoeffs[j] = newCoeffs[i];
                    newCoeffs[i] = tempC;
                    newExponents[i] = tempE;
                }
            }
        }
        Polynomial newPoly = new Polynomial(newCoeffs, newExponents);
        return newPoly;
    }

    public Polynomial add(Polynomial polynomial1) {
        polynomial1 = polynomial1.sorted();
        Polynomial p1 = this.sorted();
        int[] e1 = p1.exponents;
        double[] c1 = p1.coeffs;
        int newExponents[] = new int[e1.length + polynomial1.exponents.length];
        double newCoeffs[] = new double[c1.length + polynomial1.coeffs.length];
        int k = 0;
        int i = 0, j = 0;
        while (i < e1.length && j < polynomial1.exponents.length) {
            if (e1[i] < polynomial1.exponents[j]) {
                newExponents[k] = e1[i];
                newCoeffs[k] = c1[i];
                i++;
            } else if (e1[i] > polynomial1.exponents[j]) {
                newExponents[k] = polynomial1.exponents[j];
                newCoeffs[k] = polynomial1.coeffs[j];
                j++;
            } else {
                newExponents[k] = e1[i];
                newCoeffs[k] = c1[i] + polynomial1.coeffs[j];
                i++;
                j++;
            }
            k++;
        }
        if (i < e1.length) {
            while (i < e1.length) {
                newExponents[k] = e1[i];
                newCoeffs[k] = c1[i];
                i++;
                k++;
            }
        } else if (j < polynomial1.exponents.length) {
            while (j < polynomial1.exponents.length) {
                newExponents[k] = polynomial1.exponents[j];
                newCoeffs[k] = polynomial1.coeffs[j];
                j++;
                k++;
            }
        }
        int finalExponents[] = new int[k];
        double finalCoeffs[] = new double[k];
        for (int m = 0; m < k; m++) {
            finalExponents[m] = newExponents[m];
            finalCoeffs[m] = newCoeffs[m];
        }
        Polynomial newPoly = new Polynomial();
        newPoly.coeffs = finalCoeffs;
        newPoly.exponents = finalExponents;
        return newPoly;
    }

    public double evaluate(double x) {
        double result = 0.0;
        for (int i = 0; i < this.coeffs.length; i++) {
            result += (double) this.coeffs[i] * Math.pow(x, this.exponents[i]);
        }
        return result;
    }

    public boolean hasRoot(double x) {
        return this.evaluate(x) == 0;
    }

    public Polynomial multiply(Polynomial p) {
        Polynomial Product = new Polynomial();
        for (int i = 0; i < this.exponents.length; i++) {
            int[] newExponents = p.exponents.clone();
            double[] newCoeffs = p.coeffs.clone();
            for (int j = 0; j < p.exponents.length; j++) {
                newExponents[j] += this.exponents[i];
                newCoeffs[j] *= this.coeffs[i];
            }
            Product = Product.add(new Polynomial(newCoeffs, newExponents));
        }
        return Product;
    }

    public void saveToFile(String filename) throws IOException {
        String poly = "";
        for (int i = 0; i < this.coeffs.length; i++) {
            if (i == 0) {
                poly += this.coeffs[i];
            } else if (this.coeffs[i] > 0) {
                poly += "+" + this.coeffs[i] + "x" + this.exponents[i];
            } else if (this.coeffs[i] < 0) {
                poly += "-" + -this.coeffs[i] + "x" + this.exponents[i];
            } else {
                continue;
            }
        }
        FileWriter writer = new FileWriter(filename);
        writer.write(poly);
        writer.close();
    }
}