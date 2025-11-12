package finance.analyzer;

import lombok.Value;

@Value // Анотація Lombok
public class Transaction {
    String date;
    double amount;
    String description;
}