package il.ac.tau.cs.software1.polynomial;

/*
 * A polynomial with real coefficients: p(x) = a0 + a1*x + a2*x^2 + ... + an*x^n
 */
public class Polynomial {
	
	// TODO (Question 1): add the field(s) that represent the polynomial. Use arrays only.
	private double[] coeffs;
	/*
	 * Creates the zero polynomial: p(x) = 0 for every x.
	 */
	
	public Polynomial() {
		// TODO (Question 1): implement
		this.coeffs = new double[1];
	}

	/*
	 * Creates a new polynomial with the given coefficients:
	 * coefficients[i] is the coefficient of x^i.
	 *
	 * @pre: coefficients != null && coefficients.length >= 1
	 * @post: later changes to the given array do not change this polynomial
	 */
	public Polynomial(double[] coefficients) {
		// TODO (Question 1): implement
		double[] copy = new double[coefficients.length];
		for (int i = 0; i < coefficients.length; i++){
			copy[i] = coefficients[i];
		}
		this.coeffs = copy;
	}

	/*
	 * Returns the degree of this polynomial: the largest exponent whose coefficient is not 0.
	 * The degree of the zero polynomial is 0.
	 */
	public int getDegree() {
		// TODO (Question 1): implement
		int n = this.coeffs.length;
		for (int i = n-1; i >= 0; i--){
			if (this.coeffs[i] != 0){
				return i;
			}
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
		// TODO (Question 1): implement
		if (this.coeffs.length > n) {
			return this.coeffs[n];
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
		// TODO (Question 2): implement
		if (this.coeffs.length > n) {
			this.coeffs[n] = c;
		}
		else {
			double[] copy = new double[n+1];
			for (int i = 0; i < this.coeffs.length; i ++) {
				copy[i] = this.coeffs[i];
			}
			copy[n] = c;
			this.coeffs = copy;
		}
	}

	/*
	 * Adds the given polynomial to this polynomial, and returns the sum as a new polynomial.
	 *
	 * @post: this polynomial and the given polynomial are not changed
	 */
	public Polynomial adds(Polynomial polynomial) {
		// TODO (Question 3): implement
		if (this.getDegree() > polynomial.getDegree()) {
			double[] copy = new double[this.coeffs.length];
			for (int i = 0; i < this.coeffs.length; i++) {
				copy[i] = this.coeffs[i] + polynomial.getCoefficient(i);
			}
			Polynomial p = new Polynomial(copy);
			return p;
		}
		else {
			double[] copy = new double[polynomial.getDegree() + 1];
			for (int j = 0; j < this.getDegree() + 1; j++) {
				copy[j] = this.coeffs[j] + polynomial.getCoefficient(j);
			}
			for (int k = this.getDegree() + 1; k < polynomial.getDegree() + 1; k++) {
				copy[k] = polynomial.getCoefficient(k);
			}
			Polynomial p = new Polynomial(copy);
			return p;
		}
	}

	/*
	 * Multiplies this polynomial by the number a, and returns the result as a new polynomial.
	 *
	 * @post: this polynomial is not changed
	 */
	public Polynomial multiply(double a) {
		// TODO (Question 3): implement
		double[] copy = new double[this.coeffs.length];
		for (int i = 0; i < this.coeffs.length; i++){
			copy[i] = this.coeffs[i] * a;
		}
		Polynomial p = new Polynomial(copy);
		return p;
	}

	/*
	 * Returns the value of this polynomial for the given x.
	 */
	public double computePolynomial(double x) {
		// TODO (Question 4): implement
		double value = 0.0;
		for (int i = 0; i < this.coeffs.length; i++) {
			value += this.coeffs[i] * Math.pow(x, i);
		}
		return value;
	}

	/*
	 * Returns the first derivative of this polynomial, as a new polynomial.
	 * The first derivative of a0 + a1*x + a2*x^2 + ... + an*x^n
	 * is a1 + 2*a2*x + ... + n*an*x^(n-1).
	 *
	 * @post: this polynomial is not changed
	 */
	public Polynomial getFirstDerivation() {
		// TODO (Question 5): implement
		double[] copy = new double[this.coeffs.length];
		for (int i = 1; i < this.coeffs.length; i++) {
			copy[i-1] = i * this.coeffs[i];
		}
		Polynomial p = new Polynomial(copy);
		return p;
	}

	/*
	 * Returns true if and only if x is an extremum point (a local minimum or a local maximum)
	 * of this polynomial, according to this test: the value of the first derivative at x
	 * is 0, and the value of the second derivative at x is not 0.
	 */
	public boolean isExtrema(double x) {
		// TODO (Question 6): implement
		if (this.getFirstDerivation().computePolynomial(x) == 0 && this.getFirstDerivation().getFirstDerivation().computePolynomial(x) != 0) {
			return true;
		}
		return false;
	}
}
