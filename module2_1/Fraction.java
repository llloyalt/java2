import java.util.Scanner;

public class Fraction {
    private int numerator;
    private int denominator;

    public void input() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Введите числитель:"); numerator = sc.nextInt();
        System.out.println("Введите знаменатель:"); denominator = sc.nextInt();
        if (denominator == 0) {
            System.out.println("Знаменатель не может быть 0, ставим 1");
            denominator = 1;
        }
    }

    public void output() {
        System.out.println(numerator + "/" + denominator);
    }

    public int getNumerator() { return numerator; }
    public void setNumerator(int numerator) { this.numerator = numerator; }
    public int getDenominator() { return denominator; }
    public void setDenominator(int denominator) {
        if (denominator == 0) throw new IllegalArgumentException("Знаменатель не может быть 0");
        this.denominator = denominator;
    }

    public Fraction add(Fraction other) {
        Fraction r = new Fraction();
        r.numerator = this.numerator * other.denominator + other.numerator * this.denominator;
        r.denominator = this.denominator * other.denominator;
        return r;
    }

    public Fraction subtract(Fraction other) {
        Fraction r = new Fraction();
        r.numerator = this.numerator * other.denominator - other.numerator * this.denominator;
        r.denominator = this.denominator * other.denominator;
        return r;
    }

    public Fraction multiply(Fraction other) {
        Fraction r = new Fraction();
        r.numerator = this.numerator * other.numerator;
        r.denominator = this.denominator * other.denominator;
        return r;
    }

    public Fraction divide(Fraction other) {
        if (other.numerator == 0) throw new IllegalArgumentException("Деление на 0");
        Fraction r = new Fraction();
        r.numerator = this.numerator * other.denominator;
        r.denominator = this.denominator * other.numerator;
        return r;
    }
}