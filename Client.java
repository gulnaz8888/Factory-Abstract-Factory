package factorymethod;

public class Client {
    private final Product product;

    public Client(Factory factory) {
        product = factory.createProduct();
    }

    public Product getProduct() {
        return product;
    }
}