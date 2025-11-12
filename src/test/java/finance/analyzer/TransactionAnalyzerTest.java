package finance.analyzer;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

class TransactionAnalyzerTest {

    // Тестові дані, які використовуються у кількох тестах
    private final List<Transaction> testTransactions = Arrays.asList(
            new Transaction("01-02-2023", 1000.0, "Зарплата"),
            new Transaction("15-02-2023", -500.0, "Продукти"),
            new Transaction("28-02-2023", -200.0, "Кав'ярня"),
            new Transaction("05-03-2023", 1500.0, "Фріланс"),
            new Transaction("10-03-2023", -800.0, "Оренда"),
            new Transaction("20-03-2023", -100.0, "Кав'ярня")
    );

    @Test
    void testCalculateTotalBalance() {
        double expectedBalance = 900.0; // 1000 - 500 - 200 + 1500 - 800 - 100
        double result = TransactionAnalyzer.calculateTotalBalance(testTransactions);
        Assertions.assertEquals(expectedBalance, result, 0.001);
    }

    @Test
    void testCountTransactionsByMonth() {
        int countFeb = TransactionAnalyzer.countTransactionsByMonth(testTransactions, "02-2023");
        int countMar = TransactionAnalyzer.countTransactionsByMonth(testTransactions, "03-2023");
        Assertions.assertEquals(3, countFeb);
        Assertions.assertEquals(3, countMar);
    }

    @Test
    void testFindTopExpenses() { // Самостійна робота, тест для Задачі 5
        List<Transaction> topExpenses = TransactionAnalyzer.findTopExpenses(testTransactions);
        Assertions.assertEquals(4, topExpenses.size());
        Assertions.assertEquals(-800.0, topExpenses.get(0).getAmount());
        Assertions.assertEquals(-100.0, topExpenses.get(3).getAmount());
    }

    @Test
    void testCalculateTotalExpensesByCategory() { // Самостійна робота
        Map<String, Double> expenses = TransactionAnalyzer.calculateTotalExpensesByCategory(testTransactions);
        Assertions.assertEquals(-300.0, expenses.get("Кав'ярня"), 0.001);
        Assertions.assertEquals(-800.0, expenses.get("Оренда"), 0.001);
    }
}