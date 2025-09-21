package factorymethod;

class CheeseFactory implements Factory {
    @Override
    public Product createProduct() {
        return new Cheese();
    }
}

class ButterFactory implements Factory {
    @Override
    public Product createProduct() {
        return new Butter();
    }
}

class KurtFactory implements Factory {
    @Override
    public Product createProduct() {
        return new Kurt();
    }
}
