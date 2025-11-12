package finance.analyzer;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;

/**
 * Абстрактний клас-утиліта для читання транзакцій з CSV-файлу по URL.
 */
public abstract class TransactionCSVReader {

    // Приватний конструктор, щоб заборонити створення екземплярів
    private TransactionCSVReader() {}

    /**
     * Статичний метод для читання транзакцій з URL.
     * @param filePath URL до CSV файлу.
     * @return Список об'єктів Transaction.
     */
    public static List<Transaction> readTransactions(String filePath) {
        List<Transaction> transactions = new ArrayList<>();
        boolean isFirstLine = true; // Для пропуску заголовка

        try {
            URL url = new URL(filePath);
            // Використовуємо "UTF-8" для коректного читання кирилиці
            try (BufferedReader br = new BufferedReader(new InputStreamReader(url.openStream(), "UTF-8"))) {
                String line;
                while ((line = br.readLine()) != null) {
                    if (isFirstLine) {
                        isFirstLine = false; // Пропускаємо перший рядок (заголовок)
                        continue;
                    }
                    if (line.trim().isEmpty()) continue; // Пропускаємо порожні рядки

                    String[] values = line.split(",");
                    if (values.length >= 3) {
                        try {
                            String date = values[0].trim();
                            double amount = Double.parseDouble(values[1].trim());
                            String description = values[2].trim();

                            Transaction transaction = new Transaction(date, amount, description);
                            transactions.add(transaction);
                        } catch (NumberFormatException e) {
                            System.err.println("Помилка парсингу суми в рядку: " + line);
                        }
                    }
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return transactions;
    }
}