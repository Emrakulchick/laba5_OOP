
import java.util.List;
public class Main {
    public static void main(String[] args){
        ManagerTariff manager = new ManagerTariff();

        try {
            manager.addTariff(new InternetTariff("Онлайн XL", 180,  98, 30, true));
            manager.addTariff(new BasicTariff("Стартовий",        50,  85, 100,  50));
            manager.addTariff(new FamilyTariff("Сім'я XL",       250,  45, 70, 5));
            manager.addTariff(new BasicTariff("Легкий",       80,  62, 300, 100));
            manager.addTariff(new InternetTariff("Онлайн S",  110, 120, 10, false));
            manager.addTariff(new FamilyTariff("Сім'я ",       220,  42, 30, 3));
        } catch (IllegalArgumentException e) {
            System.err.println("Помилка при створенні тарифу: " + e.getMessage());
            return;
        }

        System.out.println("=".repeat(70));
        System.out.println("СПИСОК ТАРИФІВ КОМПАНІЇ");
        System.out.println("=".repeat(70));
        manager.printHierarchy();

        System.out.println("=".repeat(70));
        try {
            int total = manager.getTotalClientCount();
            System.out.printf("Загальна кількість клієнтів: %,d%n", total);
        } catch (IllegalStateException e) {
            System.err.println("Помилка: " + e.getMessage());
        }

        System.out.println("=".repeat(70));
        System.out.println("  ТАРИФИ (СОРТОВАНІ ЗА АБОНПЛАТОЮ — ВІД МЕНШОГО ДО БІЛЬШОГО)");
        System.out.println("=".repeat(70));
        try {
            List<Tariff> sorted = manager.sortByMonthlyPay();
            for (int i = 0; i < sorted.size(); i++) {
                System.out.printf("  %d. %s%n", i + 1, sorted.get(i));
            }
        } catch (IllegalStateException e) {
            System.err.println("Помилка: " + e.getMessage());
        }
    }
}
