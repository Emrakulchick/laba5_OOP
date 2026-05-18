public class FamilyTariff extends Tariff {
    private int members;
    private float dataGb;

    public FamilyTariff(String name, int monthlyPay, int clienCount, float dataGb, int members) {
        super(name, monthlyPay, clienCount);
        this.members = members;
        this.dataGb = dataGb;

        if (members < 1) {
            throw new IllegalArgumentException("Кількість користувачів у сімейній підписці має бути більше 0, кількість: " + members);
        }
    }

    @Override
    public String getServiceDescription() {
        return String.format("Надано інтернету: + %.2f ГБ Кількість учасників: %d", dataGb, members);

    }
}

