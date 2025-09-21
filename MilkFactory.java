package abstractfactory;

class CowFactory implements MilkFactory {
    public Cheese createCheese() {
        return new CowCheese();
    }
    public Butter createButter() {
        return new CowButter();
    }
    public Kurt createKurt() {
        return new CowKurt();
    }
}

class GoatFactory implements MilkFactory {
    public Cheese createCheese() {
        return new GoatCheese();
    }
    public Butter createButter() {
        return new GoatButter();
    }
    public Kurt createKurt() {
        return new GoatKurt();
    }
}
