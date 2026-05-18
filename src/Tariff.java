public abstract class Tariff{

    private String name;
    private int monthlyPay;
    private int clientCount;

    public Tariff (String name, int monthlyPay, int clientCount) {
    if (monthlyPay < 0){
            throw new IllegalArgumentException("Абоненська плата не може бути меншою 0: " + monthlyPay);
        }
    if(clientCount < 0){
            throw new IllegalArgumentException("Кількість клієнтів не може бути від'ємною: " + clientCount);
        }
    this.name = name;
    this.monthlyPay = monthlyPay;
    this.clientCount = clientCount;

    }

    public abstract String getServiceDescription();

    @Override
    public String toString() {
        return String.format("%-20s | %d грн/міс | %d клієнт | %s",
                name, monthlyPay, clientCount, getServiceDescription());
    }

    public int getMonthlyPay() {
        return monthlyPay;
    }
}

