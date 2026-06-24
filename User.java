import java.util.HashMap;

public class User {

    String name;
    double balance;

    HashMap<String, Integer> portfolio =
            new HashMap<>();

    public User(String name, double balance) {
        this.name = name;
        this.balance = balance;
    }

    public void buyStock(String stockName,
                         int quantity,
                         double stockPrice) {

        double totalCost = quantity * stockPrice;

        if(balance >= totalCost) {

            balance -= totalCost;

            portfolio.put(
                    stockName,
                    portfolio.getOrDefault(
                            stockName,
                            0
                    ) + quantity
            );

            System.out.println(
                    "Stock Purchased Successfully!"
            );

        } else {

            System.out.println(
                    "Insufficient Balance!"
            );
        }
    }

    public void sellStock(String stockName,
                          int quantity,
                          double stockPrice) {

        if(portfolio.containsKey(stockName)
                &&
                portfolio.get(stockName) >= quantity) {

            portfolio.put(
                    stockName,
                    portfolio.get(stockName)
                            - quantity
            );

            balance += quantity * stockPrice;

            System.out.println(
                    "Stock Sold Successfully!"
            );

        } else {

            System.out.println(
                    "Not Enough Shares!"
            );
        }
    }
}