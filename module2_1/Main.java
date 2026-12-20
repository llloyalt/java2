class Main {
    public static void main(String[] args) {
        Person p = new Person();
        p.input();
        p.output();

        City c = new City();
        c.input();
        c.output();

        Country co = new Country();
        co.input();
        co.output();

        Fraction f1 = new Fraction();
        f1.input();
        Fraction f2 = new Fraction();
        f2.input();

        System.out.print("Сложение: "); f1.add(f2).output();
        System.out.print("Вычитание: "); f1.subtract(f2).output();
        System.out.print("Умножение: "); f1.multiply(f2).output();
        System.out.print("Деление: "); f1.divide(f2).output();
    }
}