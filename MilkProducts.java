package abstractfactory;

    class CowCheese implements Cheese {
        public void create() {
            System.out.println("CowCheese");
        }
    }

    class CowButter implements Butter {
        public void create() {
            System.out.println("CowButter");
        }
    }

    class CowKurt implements Kurt {
        public void create() {
            System.out.println("CowKurt");
        }
    }

    class GoatCheese implements Cheese {
        public void create() {
            System.out.println("GoatCheese");
        }
    }

    class GoatButter implements Butter {
        public void create() {
            System.out.println("GoatButter");
        }
    }

    class GoatKurt implements Kurt {
        public void create() {
            System.out.println("GoatKurt");
        }
    }

