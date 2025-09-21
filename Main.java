package factorymethod;

public class Main {
    public static void main(String[] args) {
        Factory cheeseFactory = new CheeseFactory();
        Factory butterFactory = new ButterFactory();
        Factory kurtFactory = new KurtFactory();

        Client cheeseClient = new Client(cheeseFactory);
        Product cheese = cheeseClient.getProduct();
        cheese.prepare();
        cheese.create();
        System.out.println("-------------------");

        Client butterClient = new Client(butterFactory);
        Product butter = butterClient.getProduct();
        butter.prepare();
        butter.create();
        System.out.println("-------------------");

        Client kurtClient = new Client(kurtFactory);
        Product kurt = kurtClient.getProduct();
        kurt.prepare();
        kurt.create();
        System.out.println("-------------------");
    }
}
