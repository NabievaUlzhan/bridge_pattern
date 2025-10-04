class Bottle implements Serving {
    @Override
    public void serve(String drinkName) {
        System.out.println("Serving " + drinkName + " in a bottle");
    }
}