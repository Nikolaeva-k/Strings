package ru.netology.HW_Strings.niko;

//сумму всех продаж;
public class StatsService {
    public long amount(long[] sales) {
        long amount = 0;

        for (int i = 0; i < sales.length; i++) {
            amount = amount + sales[i];
        }
        return amount;
    }

    //среднюю сумму продаж в месяц;
    public long average(long[] sales) {
        return amount(sales) / sales.length;
    }

    //номер месяца, в котором был пик продаж, то есть осуществлены продажи на максимальную сумму*;
    public int maxSales(long[] sales) {
        int maxMonths = 0;

        for (int i = 0; i < sales.length; i++) {
            if (sales[i] >= sales[maxMonths]) {
                maxMonths = i;
            }
        }
        return maxMonths + 1;
    }

    //номер месяца, в котором был минимум продаж, то есть осуществлены продажи на минимальную сумму*;
    public int minSales(long[] sales) {
        int minMonth = 0; // номер месяца с минимальными продажами среди просмотренных ранее

        for (int i = 0; i < sales.length; i++) {
            if (sales[i] <= sales[minMonth]) { // значит, в рассматриваемом i-м месяце продаж меньше
                minMonth = i; // запомним его как минимальный
            }
        }

        return minMonth + 1; // месяца нумеруются с 1, а индексы массива с 0, нужно сдвинуть ответ на 1
    }

    //количество месяцев, в которых продажи были ниже среднего(см.п.2);
    public int monthsBelowAverage(long[] sales) {

        long avg = average(sales);
        int count = 0;

        for (int i = 0; i < sales.length; i++) {
            if (sales[i] < avg) {
                count++;
            }
        }
        return count;
    }

    //количество месяцев, в которых продажи были выше среднего (см. п.2).
    public int monthsAboveAverage(long[] sales) {

        long avg = average(sales);
        int count = 0;

        for (int i = 0; i < sales.length; i++) {
            if (sales[i] > avg) {
                count++;
            }
        }
        return count;
    }
}