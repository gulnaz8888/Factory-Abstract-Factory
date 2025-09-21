package factorymethod;

class Cheese implements Product {
    @Override
    public void prepare() {
        System.out.println("Cheese is sliced..");
    }

    @Override
    public void create() {
        System.out.println("Cheese is ready");
    }
}

class Butter implements Product {
    @Override
    public void prepare() {
        System.out.println("Butter is churned..");
    }

    @Override
    public void create() {
        System.out.println("Butter is ready");
    }
}

class Kurt implements Product {
    @Override
    public void prepare() {
        System.out.println("Doing kurt balls..");
    }

    @Override
    public void create() {
        System.out.println("Kurt is ready");
    }
}
