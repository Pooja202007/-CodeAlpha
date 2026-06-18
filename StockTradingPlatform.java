//STOCK TRADING PLATFORM
import java.util.*;

class Stock {
    String symbol;
    String name;
    double price;

    public Stock(String symbol, String name, double price) {
        this.symbol = symbol;
        this.name = name;
        this.price = price;
    }
}

class User {
    String name;
    double balance;
    HashMap<String, Integer> portfolio;

    public User(String name, double balance) {
        this.name = name;
        this.balance = balance;
        portfolio = new HashMap<>();
    }

    public void buyStock(Stock stock, int quantity) {
        double cost = stock.price * quantity;

        if (cost <= balance) {
            balance -= cost;
            portfolio.put(stock.symbol,
                    portfolio.getOrDefault(stock.symbol, 0) + quantity);

            System.out.println("Successfully bought " + quantity + " shares of " + stock.symbol);
        } else {
            System.out.println("Insufficient balance!");
        }
    }

    public void sellStock(Stock stock, int quantity) {
        int owned = portfolio.getOrDefault(stock.symbol, 0);

        if (owned >= quantity) {
            balance += stock.price * quantity;
            portfolio.put(stock.symbol, owned - quantity);

            System.out.println("Successfully sold " + quantity + " shares of " + stock.symbol);
        } else {
            System.out.println("Not enough shares to sell!");
        }
    }

    public void showPortfolio(Map<String, Stock> market) {
        System.out.println("\n----- Portfolio -----");
        double totalValue = balance;

        for (String symbol : portfolio.keySet()) {
            int qty = portfolio.get(symbol);

            if (qty > 0) {
                Stock stock = market.get(symbol);
                double value = qty * stock.price;

                System.out.println(symbol + " : " + qty + " shares = ₹" + value);
                totalValue += value;
            }
        }

        System.out.println("Cash Balance: ₹" + balance);
        System.out.println("Total Portfolio Value: ₹" + totalValue);
    }
}

public class StockTradingPlatform {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Map<String, Stock> market = new HashMap<>();

        market.put("TCS", new Stock("TCS", "Tata Consultancy Services", 3500));
        market.put("INFY", new Stock("INFY", "Infosys", 1500));
        market.put("RELI", new Stock("RELI", "Reliance", 2500));

        User user = new User("Pooja", 50000);

        while (true) {
            System.out.println("\n===== STOCK TRADING PLATFORM =====");
            System.out.println("1. View Market Data");
            System.out.println("2. Buy Stock");
            System.out.println("3. Sell Stock");
            System.out.println("4. View Portfolio");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.println("\nAvailable Stocks:");
                    for (Stock stock : market.values()) {
                        System.out.println(stock.symbol + " - "
                                + stock.name + " - ₹" + stock.price);
                    }
                    break;

                case 2:
                    System.out.print("Enter Stock Symbol: ");
                    String buySymbol = sc.next().toUpperCase();

                    if (market.containsKey(buySymbol)) {
                        System.out.print("Enter Quantity: ");
                        int qty = sc.nextInt();
                        user.buyStock(market.get(buySymbol), qty);
                    } else {
                        System.out.println("Stock not found!");
                    }
                    break;

                case 3:
                    System.out.print("Enter Stock Symbol: ");
                    String sellSymbol = sc.next().toUpperCase();

                    if (market.containsKey(sellSymbol)) {
                        System.out.print("Enter Quantity: ");
                        int qty = sc.nextInt();
                        user.sellStock(market.get(sellSymbol), qty);
                    } else {
                        System.out.println("Stock not found!");
                    }
                    break;

                case 4:
                    user.showPortfolio(market);
                    break;

                case 5:
                    System.out.println("Thank You!");
                    sc.close();
                    System.exit(0);

                default:
                    System.out.println("Invalid Choice!");
            }
        }
    }
}