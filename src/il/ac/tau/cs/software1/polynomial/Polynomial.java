package il.ac.tau.cs.software1.polynomial;

/*
 * A polynomial with real coefficients: p(x) = a0 + a1*x + a2*x^2 + ... + an*x^n
 */
public class Polynomial {

	private double[] coefficients;

	/*
	 * Creates the zero polynomial: p(x) = 0 for every x.
	 */
	public  Polynomial() {
		double[] zero_polynom = {0.0};
		this.coefficients = zero_polynom;
	}

	/*
	 * Creates a new polynomial with the given coefficients:
	 * coefficients[i] is the coefficient of x^i.
	 *
	 * @pre: coefficients != null && coefficients.length >= 1
	 * @post: later changes to the given array do not change this polynomial
	 */
	public Polynomial(double[] coefficients) {
		double[] polynom = new double[coefficients.length];
		for(int i = 0; i<coefficients.length; i++){
			polynom[i] = coefficients[i];
		}
		this.coefficients = polynom;
	}

	/*
	 * Returns the degree of this polynomial: the largest exponent whose coefficient is not 0.
	 * The degree of the zero polynomial is 0.
	 */
	public int getDegree() {
		for (int i = coefficients.length-1; i>=0; i--){
			if (this.coefficients[i] != 0){return i;}
		}
		return 0;
	}

	/*
	 * Returns the coefficient of x^n in this polynomial
	 * (which is 0 if n is larger than the degree).
	 *
	 * @pre: n >= 0
	 */
	public double getCoefficient(int n) {
		if (n<this.coefficients.length) {
			return coefficients[n];
		}
		return 0.0;
	}

	/*
	 * Sets the coefficient of x^n in this polynomial to c.
	 * n may be larger than the degree: until now that coefficient was 0, and now it is c.
	 *
	 * @pre: n >= 0
	 */
	public void setCoefficient(int n, double c) {
		if(n >= coefficients.length){
			double[] arr = new double[n+1];
			for(int i = 0; i<this.coefficients.length; i++){
				arr[i] = this.coefficients[i];
			}
			arr[n] = c;
			this.coefficients = arr;
		}
		else {
			this.coefficients[n] = c;
		}
	}

	/*
	 * Adds the given polynomial to this polynomial, and returns the sum as a new polynomial.
	 *
	 * @post: this polynomial and the given polynomial are not changed
	 */
	public Polynomial adds(Polynomial polynomial) {
		int len = max(this.getDegree(), polynomial.getDegree());
		double [] arr = new double[len+1];
		for (int i = 0; i<arr.length; i++){
			arr[i] = this.getCoefficient(i) + polynomial.getCoefficient(i);
		}
		Polynomial p = new Polynomial(arr);	
		return p;
	}

	private int max(int i, int j){
		if (i>=j)
			{return i;}
		return j;
	}
	/*
	 * Multiplies this polynomial by the number a, and returns the result as a new polynomial.
	 *
	 * @post: this polynomial is not changed
	 */
	public Polynomial multiply(double a) {
		double [] arr = new double[this.coefficients.length];
		for(int i =0; i<this.coefficients.length; i++){
			arr[i] = this.coefficients[i]*a;
		}
		Polynomial p = new Polynomial(arr);
		return p;
	}

	/*
	 * Returns the value of this polynomial for the given x.
	 */
	public double computePolynomial(double x) {
		double result = 0.0;
		for(int i=0; i<this.coefficients.length; i++){
			result += this.coefficients[i]*Math.pow(x,i);
		}
		return result;
	}

	/*
	 * Returns the first derivative of this polynomial, as a new polynomial.
	 * The first derivative of a0 + a1*x + a2*x^2 + ... + an*x^n
	 * is a1 + 2*a2*x + ... + n*an*x^(n-1).
	 *
	 * @post: this polynomial is not changed
	 */
	public Polynomial getFirstDerivation() {
		if(this.coefficients.length == 1){
			double[] arr = {0};
			Polynomial p = new Polynomial(arr);
			return p;
		}

		double[] arr = new double[this.coefficients.length-1];
		for (int i = this.coefficients.length-1; i>=1; i--){
			arr[i-1] = this.coefficients[i]*(i);
		}
		Polynomial p = new Polynomial(arr);
		return p;
	}

	/*
	 * Returns true if and only if x is an extremum point (a local minimum or a local maximum)
	 * of this polynomial, according to this test: the value of the first derivative at x
	 * is 0, and the value of the second derivative at x is not 0.
	 */
	public boolean isExtrema(double x) {
		Polynomial d1 = this.getFirstDerivation();
		Polynomial d2 = d1.getFirstDerivation();
		return (d1.computePolynomial(x) == 0 && d2.computePolynomial(x) != 0);
	}
}
