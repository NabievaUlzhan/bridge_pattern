abstract class Drink {
    protected Serving serving;

    public Drink(Serving serving) {
        this.serving = serving;
    }

    abstract void make();
}