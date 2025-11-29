import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // Create some sample stocks
        Stock apple = new Stock("AAPL", 150.0);
        Stock google = new Stock("GOOG", 2800.0);

        // Create portfolio with initial cash
        Portfolio portfolio = new Portfolio(10000.0);

        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.println("\nEnter command (buy / sell / update / show / exit):");
            String cmd = scanner.next().toLowerCase();
            if (cmd.equals("buy")) {
                System.out.print("Enter symbol (AAPL/GOOG): ");
                String sym = scanner.next().toUpperCase();
                System.out.print("Enter quantity: ");
                int qty = scanner.nextInt();
                if (sym.equals("AAPL")) portfolio.buy(apple, qty);
                else if (sym.equals("GOOG")) portfolio.buy(google, qty);
                else System.out.println("Unknown symbol");
            } else if (cmd.equals("sell")) {
                System.out.print("Enter symbol (AAPL/GOOG): ");
                String sym = scanner.next().toUpperCase();
                System.out.print("Enter quantity: ");
                int qty = scanner.nextInt();
                if (sym.equals("AAPL")) portfolio.sell(apple, qty);
                else if (sym.equals("GOOG")) portfolio.sell(google, qty);
                else System.out.println("Unknown symbol");
            } else if (cmd.equals("update")) {
                System.out.print("Enter symbol (AAPL/GOOG): ");
                String sym = scanner.next().toUpperCase();
                System.out.print("Enter new price: ");
                double newPrice = scanner.nextDouble();
                if (sym.equals("AAPL")) apple.setPrice(newPrice);
                else if (sym.equals("GOOG")) google.setPrice(newPrice);
                else System.out.println("Unknown symbol");
            } else if (cmd.equals("show")) {
                portfolio.printPortfolio();
            } else if (cmd.equals("exit")) {
                break;
            } else {
                System.out.println("Invalid command.");
            }
        }
        scanner.close();
        System.out.println("Exiting. Final portfolio:");
        portfolio.printPortfolio();
    }
}
