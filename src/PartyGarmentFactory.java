public class PartyGarmentFactory implements GarmentFactory {
    @Override
    public PartyTop createTop() {
        return new PartyTop();
    }

    @Override
    public PartyPants createPants() {
        return new PartyPants();
    }

    @Override
    public PartyShoes createShoes() {
        return new PartyShoes();
    }
}
