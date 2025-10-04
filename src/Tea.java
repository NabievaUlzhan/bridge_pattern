class Tea extends Drink {
    public Tea(Serving serving) {
        super(serving);
    }

    @Override
    void make() {
        System.out.print("Tea ready. ");
        serving.serve("Tea");
    }
}