package finance.analyzer;

import java.util.List;
import java.util.Map;

public class Main {

    // URL до CSV-файлу з транзакціями
    private static final String FILE_PATH = "https://informer.com.ua/dut/java/pr2.csv";

    // Місяць для аналізу
    private static final String MONTH_TO_ANALYZE = "01-2024";

    // Масштаб для візуалізації (* = 1000) (Самостійна робота)
    private static final double EXPENSE_VISUALIZATION_SCALE = 1000.0;

    public static void main(String[] args) {

        // Читання даних (Задача 1)
        List<Transaction> transactions = TransactionCSVReader.readTransactions(FILE_PATH);
        if (transactions.isEmpty()) {
            System.out.println("❌ Не вдалося прочитати дані транзакцій або файл порожній.");
            return;
        }
        System.out.println("✅ Дані успішно завантажено. " + transactions.size() + " транзакцій знайдено.");
        System.out.println("---");

        // Аналіз та звітування

        // Загальний баланс
        double totalBalance = TransactionAnalyzer.calculateTotalBalance(transactions);
        TransactionReportGenerator.printBalanceReport(totalBalance);

        // Кількість транзакцій за місяць
        int transactionsCount = TransactionAnalyzer.countTransactionsByMonth(transactions, MONTH_TO_ANALYZE);
        TransactionReportGenerator.printTransactionsCountByMonth(MONTH_TO_ANALYZE, transactionsCount);

        // 10 найбільших витрат
        List<Transaction> topExpenses = TransactionAnalyzer.findTopExpenses(transactions);
        TransactionReportGenerator.printTopExpensesReport(topExpenses);


        // Найбільша/найменша витрата
        Transaction largestExpense = TransactionAnalyzer.findLargestExpense(transactions);
        Transaction smallestExpense = TransactionAnalyzer.findSmallestExpense(transactions);
        TransactionReportGenerator.printMinMaxExpenses(largestExpense, smallestExpense);

        // Звіт по категоріях
        Map<String, Double> expensesByCategory = TransactionAnalyzer.calculateTotalExpensesByCategory(transactions);
        TransactionReportGenerator.printExpensesByCategoryReport(expensesByCategory, EXPENSE_VISUALIZATION_SCALE);

        // Звіт по місяцях
        Map<String, Double> expensesByMonth = TransactionAnalyzer.calculateTotalExpensesByMonth(transactions);
        TransactionReportGenerator.printExpensesByMonthReport(expensesByMonth, EXPENSE_VISUALIZATION_SCALE);
    }
}