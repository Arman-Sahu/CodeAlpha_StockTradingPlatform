import java.util.*;
import java.io.*;

public class TradingPlatform {

    static ArrayList<Stock> market =
            new ArrayList<>();

    static Scanner sc =
            new Scanner(System.in);

    static User user =
            new User("Kartik", 100000);

    public static void main(String[] args)
            throws Exception {

        market.add(
                new Stock("TCS", 3500)
        );

        market.add(
                new Stock("INFOSYS", 1500)
        );

        market.add(
                new Stock("WIPRO", 450)
        );

        market.add(
                new Stock("RELIANCE", 2800)
        );

        while(true) {

            System.out.println(
                    "\n===== STOCK TRADING PLATFORM ====="
            );

            System.out.println(
                    "1. View Market"
            );

            System.out.println(
                    "2. Buy Stock"
            );

            System.out.println(
                    "3. Sell Stock"
            );

            System.out.println(
                    "4. View Portfolio"
            );

            System.out.println(
                    "5. Save Portfolio"
            );

            System.out.println(
                    "6. Exit"
            );

            System.out.print(
                    "Enter Choice: "
            );

            int choice =
                    sc.nextInt();

            switch(choice) {

                case 1:
                    displayMarket();
                    break;

                case 2:
                    buyStock();
                    break;

                case 3:
                    sellStock();
                    break;

                case 4:
                    displayPortfolio();
                    break;

                case 5:
                    savePortfolio();
                    break;

                case 6:
                    System.exit(0);
            }
        }
    }

    static void displayMarket() {

        System.out.println(
                "\nMarket Data"
        );

        for(Stock s : market) {

            System.out.println(
                    s.stockName +
                            " : ₹" +
                            s.price
            );
        }
    }

    static void buyStock() {

        System.out.print(
                "Enter Stock Name: "
        );

        String name =
                sc.next().toUpperCase();

        System.out.print(
                "Enter Quantity: "
        );

        int qty =
                sc.nextInt();

        for(Stock s : market) {

            if(s.stockName.equals(name)) {

                user.buyStock(
                        name,
                        qty,
                        s.price
                );

                return;
            }
        }

        System.out.println(
                "Stock Not Found!"
        );
    }

    static void sellStock() {

        System.out.print(
                "Enter Stock Name: "
        );

        String name =
                sc.next().toUpperCase();

        System.out.print(
                "Enter Quantity: "
        );

        int qty =
                sc.nextInt();

        for(Stock s : market) {

            if(s.stockName.equals(name)) {

                user.sellStock(
                        name,
                        qty,
                        s.price
                );

                return;
            }
        }

        System.out.println(
                "Stock Not Found!"
        );
    }

    static void displayPortfolio() {

        System.out.println(
                "\n===== PORTFOLIO ====="
        );

        System.out.println(
                "Balance: ₹"
                        + user.balance
        );

        for(Map.Entry<String,Integer>
                entry :
                user.portfolio.entrySet()) {

            System.out.println(
                    entry.getKey()
                            + " : "
                            + entry.getValue()
                            + " Shares"
            );
        }
    }

    static void savePortfolio()
            throws Exception {

        FileWriter fw =
                new FileWriter(
                        "portfolio.txt"
                );

        fw.write(
                "User: "
                        + user.name
                        + "\n"
        );

        fw.write(
                "Balance: ₹"
                        + user.balance
                        + "\n"
        );

        for(Map.Entry<String,Integer>
                entry :
                user.portfolio.entrySet()) {

            fw.write(
                    entry.getKey()
                            + " : "
                            + entry.getValue()
                            + "\n"
            );
        }

        fw.close();

        System.out.println(
                "Portfolio Saved!"
        );
    }
}