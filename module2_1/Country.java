import java.util.Scanner;

public class Country {
    private String name;
    private String continent;
    private int population;
    private String phoneCode;
    private String capital;
    private String[] cities;

    public void input() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Название страны:"); name = sc.nextLine();
        System.out.println("Континент:"); continent = sc.nextLine();
        System.out.println("Население:"); population = sc.nextInt();
        sc.nextLine();
        System.out.println("Телефонный код:"); phoneCode = sc.nextLine();
        System.out.println("Столица:"); capital = sc.nextLine();
        System.out.println("Сколько городов ввести?"); int n = sc.nextInt();
        sc.nextLine();
        cities = new String[n];
        for (int i = 0; i < n; i++) {
            System.out.println("Город " + (i + 1) + ":");
            cities[i] = sc.nextLine();
        }
    }

    public void output() {
        System.out.println("Страна: " + name);
        System.out.println("Континент: " + continent);
        System.out.println("Население: " + population);
        System.out.println("Телефонный код: " + phoneCode);
        System.out.println("Столица: " + capital);
        System.out.print("Города: ");
        for (int i = 0; i < cities.length; i++) System.out.print(cities[i] + " ");
        System.out.println();
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getContinent() { return continent; }
    public void setContinent(String continent) { this.continent = continent; }
    public int getPopulation() { return population; }
    public void setPopulation(int population) { this.population = population; }
    public String getPhoneCode() { return phoneCode; }
    public void setPhoneCode(String phoneCode) { this.phoneCode = phoneCode; }
    public String getCapital() { return capital; }
    public void setCapital(String capital) { this.capital = capital; }
    public String[] getCities() { return cities; }
    public void setCities(String[] cities) { this.cities = cities; }
}