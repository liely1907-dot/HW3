package il.ac.tau.cs.software1.polynomial;

/*
 * A polynomial with real coefficients: p(x) = a0 + a1*x + a2*x^2 + ... + an*x^n
 */
public class Polynomial {

	// TODO (Question 1): add the field(s) that represent the polynomial. Use arrays only.
	private double [] arr_p;
	/*
	 * Creates the zero polynomial: p(x) = 0 for every x.
	 */
	public Polynomial() {
		this.arr_p = new double [1];
		this.arr_p[0] = 0;
	}

	/*
	 * Creates a new polynomial with the given coefficients:
	 * coefficients[i] is the coefficient of x^i.
	 *
	 * @pre: coefficients != null && coefficients.length >= 1
	 * @post: later changes to the given array do not change this polynomial
	 */
	public Polynomial(double[] coefficients) {
		this.arr_p = coefficients.clone();
	}

	/*
	 * Returns the degree of this polynomial: the largest exponent whose coefficient is not 0.
	 * The degree of the zero polynomial is 0.
	 */
	public int getDegree() {
		for(int i = this.arr_p.length - 1; i >= 0; i--){
			if (this.arr_p[i] != 0){ return i;}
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
		if (n < this.arr_p.length){
			return arr_p[n];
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
		if (n < this.arr_p.length){
			this.arr_p[n] = c;
		}
		else {
			double [] new_arr = new double[n+1];
			new_arr[n] = c;
			for (int i = 0; i < this.arr_p.length; i++){
				new_arr[i] = arr_p[i];
			}
			this.arr_p = new_arr;
		}
	}

	/*
	 * Adds the given polynomial to this polynomial, and returns the sum as a new polynomial.
	 *
	 * @post: this polynomial and the given polynomial are not changed
	 */
	public Polynomial adds(Polynomial polynomial) {
		double[] res_co;
		if (polynomial.arr_p.length > this.arr_p.length){
			res_co = adds_helper(polynomial.arr_p, this.arr_p);
		}
		else{
			res_co = adds_helper(this.arr_p, polynomial.arr_p);
		}
		Polynomial res = new Polynomial(res_co);

		return res;
	}
	private double[] adds_helper(double[] arr_max, double[] arr_min){
		double[] res = arr_max.clone();
		for (int i = 0; i < arr_min.length; i++){
			res[i] += arr_min[i];
		}
		return res;
		
	}

	/*
	 * Multiplies this polynomial by the number a, and returns the result as a new polynomial.
	 *
	 * @post: this polynomial is not changed
	 */
	public Polynomial multiply(double a) {
		double[] res_co = this.arr_p.clone();
		for (int i = 0; i < res_co.length; i++){
			res_co[i] *= a;
		}
		Polynomial res = new Polynomial(res_co);
		return res;
	}

	/*
	 * Returns the value of this polynomial for the given x.
	 */
	public double computePolynomial(double x) {
		double res = 0.0;
		for (int i = 0; i < this.getDegree() + 1; i++){
			res += this.arr_p[i] * Math.pow(x, i);
		}
		return res;
	}

	/*
	 * Returns the first derivative of this polynomial, as a new polynomial.
	 * The first derivative of a0 + a1*x + a2*x^2 + ... + an*x^n
	 * is a1 + 2*a2*x + ... + n*an*x^(n-1).
	 *
	 * @post: this polynomial is not changed
	 */
	public Polynomial getFirstDerivation() {
		if (this.arr_p.length <= 1) {return new Polynomial();}
		double[] res_co = new double[this.arr_p.length-1];
		for (int i = 0; i < res_co.length; i++){
			res_co[i] = (i + 1) * this.arr_p[i+1];
		}
		Polynomial res = new Polynomial(res_co);
		return res;
	}

	/*
	 * Returns true if and only if x is an extremum point (a local minimum or a local maximum)
	 * of this polynomial, according to this test: the value of the first derivative at x
	 * is 0, and the value of the second derivative at x is not 0.
	 */
	public boolean isExtrema(double x) {
		Polynomial p_der1 = this.getFirstDerivation();
		Polynomial p_der2 = p_der1.getFirstDerivation();
		if (p_der1.computePolynomial(x) != 0){
			return false;
		}
		if (p_der2.computePolynomial(x) == 0){
				return false;
		}
		return true;
	}
}
