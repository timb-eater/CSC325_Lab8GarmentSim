public class CasualGarmentFactory implements GarmentFactory {
    @Override
    public CasualTop createTop() {
        return new CasualTop();
    }

    @Override
    public CasualPants createPants() {
        return new CasualPants();
    }

    @Override
    public CasualShoes createShoes() {
        return new CasualShoes();
    }
}
