package finance.analyzer;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * Абстрактний клас-утиліта для аналізу списку транзакцій.
 */
public abstract class TransactionAnalyzer {

    // Приватний конструктор, щоб заборонити створення екземплярів
    private TransactionAnalyzer() {}

    // Форматер для дат, що використовуються у CSV (dd-MM-yyyy)
    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("dd-MM-yyyy");

    /**
     * Розрахунок загального балансу.
     */
    public static double calculateTotalBalance(List<Transaction> transactions) {
        return transactions.stream()
                .mapToDouble(Transaction::getAmount) // Використовуємо геттер з Lombok
                .sum();
    }

    /**
     * Задача 3: Підрахунок транзакцій за місяць.
     * @param monthYear Формат "MM-yyyy" (напр., "01-2024").
     */
    public static int countTransactionsByMonth(List<Transaction> transactions, String monthYear) {
        return (int) transactions.stream()
                .filter(transaction -> {
                    try {
                        LocalDate date = LocalDate.parse(transaction.getDate(), DATE_FORMATTER);
                        String transactionMonthYear = date.format(DateTimeFormatter.ofPattern("MM-yyyy"));
                        return transactionMonthYear.equals(monthYear);
                    } catch (Exception e) {
                        return false; // Ігноруємо транзакції з невірним форматом дати
                    }
                })
                .count();
    }

    /**
     * Пошук 10 найбільших витрат.
     */
    public static List<Transaction> findTopExpenses(List<Transaction> transactions) {
        return transactions.stream()
                .filter(t -> t.getAmount() < 0) // Фільтруємо лише витрати
                .sorted(Comparator.comparing(Transaction::getAmount)) // Сортуємо (найбільша витрата = найменше число)
                .limit(10) // Обмежуємо до 10
                .collect(Collectors.toList());
    }

    // --- Самостійна робота (Вимога 5) ---

    /**
     * Визначення найбільшої витрати (найбільш від'ємне число).
     */
    public static Transaction findLargestExpense(List<Transaction> transactions) {
        return transactions.stream()
                .filter(t -> t.getAmount() < 0)
                .min(Comparator.comparing(Transaction::getAmount))
                .orElse(null);
    }

    /**
     * Визначення найменшої витрати (найменш від'ємне число).
     */
    public static Transaction findSmallestExpense(List<Transaction> transactions) {
        return transactions.stream()
                .filter(t -> t.getAmount() < 0)
                .max(Comparator.comparing(Transaction::getAmount))
                .orElse(null);
    }

    /**
     * Розрахунок сумарних витрат по категоріях.
     */
    public static Map<String, Double> calculateTotalExpensesByCategory(List<Transaction> transactions) {
        return transactions.stream()
                .filter(t -> t.getAmount() < 0)
                .collect(Collectors.groupingBy(
                        Transaction::getDescription, // Групуємо за описом
                        Collectors.summingDouble(Transaction::getAmount) // Сумуємо витрати
                ));
    }

    /**
     * Розрахунок сумарних витрат по місяцях.
     */
    public static Map<String, Double> calculateTotalExpensesByMonth(List<Transaction> transactions) {
        return transactions.stream()
                .filter(t -> t.getAmount() < 0)
                .collect(Collectors.groupingBy(
                        t -> {
                            try {
                                return LocalDate.parse(t.getDate(), DATE_FORMATTER).format(DateTimeFormatter.ofPattern("MM-yyyy"));
                            } catch (Exception e) {
                                return "Невідома дата";
                            }
                        },
                        Collectors.summingDouble(Transaction::getAmount)
                ));
    }
}