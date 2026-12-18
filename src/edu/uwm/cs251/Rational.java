package edu.uwm.cs251;

/**
 * An immutable class representing rational numbers.
 * It can only represent rationals in which both the 
 * numerator and denominator are 32 bit integers, 
 * and the denominator positive.
 */
public final class Rational implements Comparable<Rational> {

	private final int den, num;
	// Data Structure invariant:
	// den must be positive and if num is zero, must be 1.
	// If num is not zero than the gcd of the two
	// must be one.

	/**
	 * Create the rational number n/1.
	 * @param n integer value
	 */
	public Rational(int n) {
		num = n;
		den = 1;
	}

	/**
	 * Return the (positive) greatest common divisor
	 * of two non-negative integers.
	 * If one (or both) are 0, return the largest of the absolute
	 * values of the two numbers.
	 * In other words, return the largest positive number n
	 * such that n divides both a and b.  
	 * For example the GCD of -12 and 18 is 6.
	 * As a special case: the gcd of Long.MIN_VALUE and itself, is itself.
	 * @param a first number
	 * @param b second number
	 * @return GCD of the two arguments
	 */
	public static long gcd(long a, long b) {
		a = a > 0 ? -a : a;
		b = b > 0 ? -b : b;
		while (b != 0) {
			long remainder = a % b;
			a = b;
			b = remainder;
		}
		return a == Long.MIN_VALUE ? Long.MIN_VALUE : -a;
	}

	/**
	 * Create the representation of m/n as a rational number.
	 * @param m numerator
	 * @param n denominator, must not be zero
	 * @exception ArithmeticException if m/n cannot be represented as a ration of two ints,
	 * where the denominator is positive.  For example, if n is zero, or if m is 1, and
	 * n is Integer.MIN_VALUE.
	 * 
	 */
	public Rational(int m, int n) {
		this((long)m, (long)n); // let the private constructor handle all the work.
	}

	// Internal constructor so that intermediate computatiosn can get bigger than
	// the size of an int.
	private Rational (long m, long n) {
		if (n == 0) throw new ArithmeticException("zero denominator");
		if (m == 0) {
			num = 0;
			den = 1;
			return;
		}

		long divisor = gcd(m, n);
		if (divisor == Long.MIN_VALUE) {
			m = 1;
			n = 1;
		} else {
			m /= divisor;
			n /= divisor;
		}
		if (n < 0) {
			if (m == Long.MIN_VALUE || n == Long.MIN_VALUE) {
				throw new ArithmeticException("rational is out of range");
			}
			m = -m;
			n = -n;
		}
		num = Math.toIntExact(m); // will throw ArithmeticException if out of range
		den = Math.toIntExact(n);
	}

	public static final Rational ZERO = new Rational(0,1);
	public static final Rational ONE = new Rational(1);
	public static final Rational TWO = new Rational(2);
	public static final Rational HALF = new Rational(1,2);

	@Override
	public String toString() {
		return num + "/" + den;
	}

	/**
	 * Return the rational with the given output.
	 * This method should accept strings of the form m/n
	 * so that <code>r.equals(fromString(r.toString())</code> returns true
	 * @param s string, must not be null
	 * @exception IllegalArgumentException if there is no '/' in the string, or the denominator is zero
	 * @exception NumberFormatException if either number is badly formatted
	 * @return rational described by the string
	 * @exception ArithmeticException if the rational number cannot be represented.
	 */
	public static Rational fromString(String s) {
		int slash = s.indexOf('/');
		if (slash < 0) throw new IllegalArgumentException("missing '/'");
		int numerator = Integer.parseInt(s.substring(0, slash));
		int denominator = Integer.parseInt(s.substring(slash + 1));
		return new Rational(numerator, denominator);
	}

	/**
	 * Convert this rational to its closest double approximation.
	 * @return the closest double approximation
	 */
	public double asDouble() {
		return (double)num / den;
	}

	@Override
	public boolean equals(Object x) {
		if (this == x) return true;
		if (!(x instanceof Rational)) return false;
		Rational other = (Rational)x;
		return num == other.num && den == other.den;
	}

	@Override
	public int hashCode() {
		return Double.hashCode(asDouble());
	}

	@Override
	public int compareTo(Rational r) {
		long left = (long)num * r.den;
		long right = (long)r.num * den;
		return Long.compare(left, right);
	}

	/**
	 * Return the sum of this rational and the argument.
	 * @param r rational to add, must not be null
	 * @return rational that is the number of this and r.
	 * @exception ArithmeticException if the resulting rational cannot be
	 * represented as m/n where both m and n are ints and n is positive.
	 */
	public Rational add(Rational r) {
		if (r == null) throw new NullPointerException("r");
		long numerator = (long)num * r.den + (long)r.num * den;
		long denominator = (long)den * r.den;
		return new Rational(numerator, denominator);
	}
	
	/**
	 * Return the additive inverse of this rational.
	 * @return the negative of this rational
	 * @exception ArithmeticException if the result cannot be represented
	 */
	public Rational neg() {
		return new Rational(-(long)num, den);
	}
	
	/**
	 * Return the product of this rational and the argument.
	 * @param r rational to multiply, must not be null
	 * @return the product of this rational and r
	 * @exception NullPointerException if r is null
	 * @exception ArithmeticException if the result cannot be represented
	 */
	public Rational mul(Rational r) {
		if (r == null) throw new NullPointerException("r");
		return new Rational((long)num * r.num, (long)den * r.den);
	}
	
	/**
	 * Return the multiplicative inverse of this rational.
	 * @return the inverse of this rational
	 * @exception ArithmeticException if this rational is zero or its inverse cannot be represented
	 */
	public Rational inv() {
		return new Rational(den, num);
	}
}
