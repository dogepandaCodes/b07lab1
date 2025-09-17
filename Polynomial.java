class Polynomial{
    double[] coeffs;

    public Polynomial(double[] c){
        coeffs = c;
    }

    public Polynomial(){
        coeffs = new double[0];
    }

    public String setCoeffs(double[] c){
        String poly = "";
        for (int i = 0; i<c.length; i++){
            if (i == 0){
                poly += c[i];
            }
            else if (c[i] > 0){
                poly += " + " + c[i] + "x^" + i;
            }
            else if (c[i] < 0){
                poly += " - " + -c[i] + "x^" + i;
            }
            else{
                continue;
            }
        }
        return poly;
    }

    public Polynomial add(Polynomial polynomial1){
        int size = Math.max(this.coeffs.length, polynomial1.coeffs.length);
        double[] newCoeffs = new double[size];
        for (int i = 0; i<newCoeffs.length; i++){
            if (i < this.coeffs.length && i < polynomial1.coeffs.length){
                newCoeffs[i] = this.coeffs[i] + polynomial1.coeffs[i];
            }
            else if (i < this.coeffs.length){
                newCoeffs[i] = this.coeffs[i];
            }
            else{
                newCoeffs[i] = polynomial1.coeffs[i];
            }
        }
        Polynomial newPoly = new Polynomial();
        newPoly.coeffs = newCoeffs;
        return newPoly;
    }

    public double evaluate(double x){
        int power = 1;
        double result = 0;
        for (int i = 0; i<this.coeffs.length; i++){
            result += (double)this.coeffs[i] * Math.pow(x, power);
            power += 1;
        }
        return result;
    }

    public boolean hasRoot(double x){
        return this.evaluate(x) == 0;
    }
}
    