public class BasicTariff extends Tariff {
    private int freeMinutes;
    private int freeSms;

    public BasicTariff(String name, int monthlyPay, int clienCount, int freeMinutes, int freeSms) {
        super(name, monthlyPay, clienCount);
        this.freeMinutes = freeMinutes;
        this.freeSms = freeSms;
    }

    @Override
    public String getServiceDescription(){
        return String.format("Базовий: %d хв + %d SMS", freeMinutes, freeSms);
    }
}
