package abstractfactory;

interface MilkFactory {
    abstractfactory.Cheese createCheese();
    abstractfactory.Butter createButter();
    abstractfactory.Kurt createKurt();
}
