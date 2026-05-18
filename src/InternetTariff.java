public class InternetTariff extends Tariff{
    private float dataGb;
    private boolean unlimitedSms;

    public InternetTariff(String name, int monthlyPay, int clienCount, float dataGb, boolean unlimitedSms) {
        super(name, monthlyPay, clienCount);
        this.dataGb = dataGb;
        this.unlimitedSms = unlimitedSms;

        if(this.dataGb <= 0){
            throw new IllegalArgumentException("Обсяг інтернету має бути більше 0, отримано: " + this.dataGb);
        }
    }

    @Override
    public String getServiceDescription(){
        return String.format("Надано інтернету: %.2f ГБ%s", dataGb, unlimitedSms ? "Надано безлімітні смс: " : "");
    }

}
