class Coffee extends Drink {
    public Coffee(Serving serving) {
        super(serving);
    }

    @Override
    void make() {
        System.out.print("Coffee ready. ");
        serving.serve("Coffee");
    }
}