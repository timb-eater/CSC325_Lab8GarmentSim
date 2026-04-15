public class Main {
    public static void main() {
        /*uses the Abstract Factory pattern since
        * there are multiple classes that have the
        * same base behavior (casual top, professional
        * top), and because the code needs to be
        * extendable and not need to change the
        * core code.*/
        CasualGarmentFactory casual = new CasualGarmentFactory();
        System.out.println("CASUAL");
        printFactory(casual);

        ProfessionalGarmentFactory pro = new ProfessionalGarmentFactory();
        System.out.println("PROFESSIONAL");
        printFactory(pro);

        PartyGarmentFactory party = new PartyGarmentFactory();
        System.out.println("PARTY");
        printFactory(party);
    }

    public static void printFactory(GarmentFactory factory){
        Top top = factory.createTop();
        Pants pants = factory.createPants();
        Shoes shoes = factory.createShoes();

        System.out.printf("Top type: %s\nTop size: %s\n", top.getType(), top.getTopSize());
        System.out.printf("Pants type: %s\nPants size: %s\n", pants.getType(), pants.getPantsSize());
        System.out.printf("Shoes type: %s\nShoes size: %s\n", shoes.getType(), shoes.getShoeSize());
        System.out.println("==========");
    }
}
