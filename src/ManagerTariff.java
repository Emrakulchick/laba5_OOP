import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;


public class ManagerTariff {
    private List<Tariff> tariffs;

    public ManagerTariff(){
        this.tariffs = new ArrayList<>();
    }

    public void addTariff(Tariff tariff){
        if(tariff == null){
            throw new IllegalArgumentException("Ви не обрали тариф");
        }
        tariffs.add(tariff);
    }

    public int getTotalClientCount(){
        if(tariffs.isEmpty()){
            throw new IllegalStateException("Список клієнтів порожній - неможливо підрахувати клієнтів");
        }
        return tariffs.size();
    }

    public List<Tariff> sortByMonthlyPay() {
        if (tariffs.isEmpty()) {
            throw new IllegalStateException("Список клієнтів порожній - нічого сортувати");
        }
        List<Tariff> sorted = new ArrayList<>(tariffs);
        sorted.sort(Comparator.comparingDouble(Tariff::getMonthlyPay));
        return sorted;
    }

    public  void printHierarchy() {
        if (tariffs.isEmpty()) {
            throw new IllegalStateException("Список клієнтів порожній");
        }
        for (int i = 0; i < tariffs.size(); i++) {
            System.out.printf("  %d. %s%n", i + 1, tariffs.get(i));
        }
    }

    public List<Tariff> getTariffs(){
        return List.copyOf(tariffs);
    }
}

