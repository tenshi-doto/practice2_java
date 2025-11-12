package finance.analyzer;

import java.util.List;
import java.util.Map;

/**
 * Абстрактний клас-утиліта для виведення фінансових звітів у консоль.
 */
public abstract class TransactionReportGenerator {

    // Приватний конструктор, щоб заборонити створення екземплярів
    private TransactionReportGenerator() {}

    /**
     * Задача 4: Виведення балансу.
     */
    public static void printBalanceReport(double totalBalance) {
        System.out.printf("💸 Загальний баланс: %.2f\n", totalBalance);
    }

    /**
     * [cite_start]Задача 4: Виведення кількості транзакцій за місяць.
     */
    public static void printTransactionsCountByMonth(String monthYear, int count) {
        System.out.printf("🗓️ Кількість транзакцій за %s: %d\n", monthYear, count);
    }

    /**
     * [cite_start]Задача 5: Виведення 10 найбільших витрат.
     */
    public static void printTopExpensesReport(List<Transaction> topExpenses) {
        System.out.println("\n🔥 10 найбільших витрат:");
        if (topExpenses.isEmpty()) {
            System.out.println("Витрати не знайдені.");
            return;
        }
        for (Transaction expense : topExpenses) {
            System.out.printf("- %s: %.2f\n", expense.getDescription(), expense.getAmount());
        }
    }

    // --- Самостійна робота (Вимога 5) ---

    /**
     * Звіт по категоріях з візуалізацією (* = 1000).
     */
    public static void printExpensesByCategoryReport(Map<String, Double> expensesByCategory, double scale) {
        System.out.println("\n📈 Сумарні витрати по категоріях (1 '*' = " + scale + "):");
        expensesByCategory.entrySet().stream()
                .sorted(Map.Entry.comparingByValue()) // Сортуємо (найбільша витрата спочатку)
                .forEach(entry -> {
                    String category = entry.getKey();
                    double totalExpense = entry.getValue();

                    int stars = (int) Math.round(Math.abs(totalExpense) / scale);
                    String visualization = "*".repeat(Math.max(0, stars));

                    System.out.printf("- %-20s: %.2f | %s\n", category, totalExpense, visualization);
                });
    }

    /**
     * [cite_start]Самостійна робота: Звіт по місяцях з візуалізацією.
     */
    public static void printExpensesByMonthReport(Map<String, Double> expensesByMonth, double scale) {
        System.out.println("\n📅 Сумарні витрати по місяцях (1 '*' = " + scale + "):");
        expensesByMonth.entrySet().stream()
                .sorted(Map.Entry.comparingByKey()) // Сортуємо за датою
                .forEach(entry -> {
                    String monthYear = entry.getKey();
                    double totalExpense = entry.getValue();

                    int stars = (int) Math.round(Math.abs(totalExpense) / scale);
                    String visualization = "*".repeat(Math.max(0, stars));

                    System.out.printf("- %s: %.2f | %s\n", monthYear, totalExpense, visualization);
                });
    }

    /**
     * [cite_start]Самостійна робота: Звіт про найбільшу та найменшу витрату.
     */
    public static void printMinMaxExpenses(Transaction largestExpense, Transaction smallestExpense) {
        System.out.println("\n🌟 Аналіз найбільшої/найменшої витрати:");
        if (largestExpense != null) {
            System.out.printf("- Найбільша витрата: %.2f (%s, %s)\n",
                    largestExpense.getAmount(), largestExpense.getDescription(), largestExpense.getDate());
        }
        if (smallestExpense != null) {
            System.out.printf("- Найменша витрата: %.2f (%s, %s)\n",
                    smallestExpense.getAmount(), smallestExpense.getDescription(), smallestExpense.getDate());
        }
    }
}