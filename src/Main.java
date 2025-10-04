//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Drink coffeeInCup = new Coffee(new Cup());
        coffeeInCup.make();

        Drink teaInBottle = new Tea(new Bottle());
        teaInBottle.make();

        Drink coffeeInBottle = new Coffee(new Bottle());
        coffeeInBottle.make();
    }
}