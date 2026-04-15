public class ProfessionalGarmentFactory implements GarmentFactory {
    @Override
    public ProfessionalTop createTop() {
        return new ProfessionalTop();
    }

    @Override
    public ProfessionalPants createPants() {
        return new ProfessionalPants();
    }

    @Override
    public ProfessionalShoes createShoes() {
        return new ProfessionalShoes();
    }
}
