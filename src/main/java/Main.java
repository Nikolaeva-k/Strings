import ru.netology.HW_Strings.niko.StatsService;

public class Main {
    public static void main(String[] args) {

        StatsService service = new StatsService();

        long[] sales = {8, 15, 13, 15, 17, 20, 19, 20, 7, 14, 14, 18};

        System.out.println("Сумма всех продаж: " + service.amount(sales));

        // средняя сумма продаж
        System.out.println("Средняя сумма продаж: " + service.average(sales));

        // месяц с максимальными продажами
        System.out.println("Месяц с максимальными продажами: " + service.maxSales(sales));

        // месяц с минимальными продажами
        System.out.println("Месяц с минимальными продажами: " + service.minSales(sales));

        // количество месяцев ниже среднего
        System.out.println("Количество месяцев ниже среднего: " + service.monthsBelowAverage(sales));

        // количество месяцев выше среднего
        System.out.println("Количество месяцев выше среднего: " + service.monthsAboveAverage(sales));
    }
}
