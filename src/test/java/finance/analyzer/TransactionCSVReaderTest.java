package finance.analyzer;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.util.List;

class TransactionCSVReaderTest {

    private static final String TEST_FILE_PATH = "https://informer.com.ua/dut/java/pr2.csv";

    @Test
    void testReadTransactions() {
        List<Transaction> transactions = TransactionCSVReader.readTransactions(TEST_FILE_PATH);

        Assertions.assertFalse(transactions.isEmpty(), "Список транзакцій не повинен бути порожнім");

        Transaction firstTransaction = transactions.get(0);
        Assertions.assertEquals("07-12-2023", firstTransaction.getDate());
        Assertions.assertEquals(-1200.0, firstTransaction.getAmount()); // <--- ОСЬ ВИПРАВЛЕННЯ
        Assertions.assertEquals("Аптека", firstTransaction.getDescription());
    }
}