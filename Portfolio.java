import java.util.HashMap;
import java.util.Map;

public class Portfolio {
    private double cash;
    private Map<String, Position> positions;

    public Portfolio(double initialCash) {
        this.cash = initialCash;
        this.positions = new HashMap<>();
    }

    public double getCash() {
        return cash;
    }

    public void buy(Stock stock, int qty) {
        double cost = stock.getPrice() * qty;
        if (cost > cash) {
            System.out.println("Not enough cash to buy " + qty + " shares of " + stock.getSymbol());
            return;
        }
        cash -= cost;
        String sym = stock.getSymbol();
        if (positions.containsKey(sym)) {
            positions.get(sym).addShares(qty, stock.getPrice());
        } else {
            positions.put(sym, new Position(stock, qty, stock.getPrice()));
        }
        System.out.println("Bought " + qty + " shares of " + sym + " at " + stock.getPrice());
    }

    public void sell(Stock stock, int qty) {
        String sym = stock.getSymbol();
        if (!positions.containsKey(sym)) {
            System.out.println("No holdings of " + sym);
            return;
        }
        Position pos = positions.get(sym);
        if (qty > pos.getQuantity()) {
            System.out.println("Not enough shares to sell: you have " + pos.getQuantity());
            return;
        }
        double proceeds = stock.getPrice() * qty;
        cash += proceeds;
        pos.removeShares(qty);
        System.out.println("Sold " + qty + " shares of " + sym + " at " + stock.getPrice());
        if (pos.getQuantity() == 0) {
            positions.remove(sym);
        }
    }

    public void printPortfolio() {
        System.out.println("===== Portfolio =====");
        System.out.println("Cash: " + String.format("%.2f", cash));
        if (positions.isEmpty()) {
            System.out.println("No stock holdings.");
        } else {
            System.out.println("Holdings:");
            for (Position pos : positions.values()) {
                System.out.println("  " + pos + ", Market Value: " + String.format("%.2f", pos.marketValue())
                        + ", Unrealized P/L: " + String.format("%.2f", pos.unrealizedPL()));
            }
        }
        System.out.println("=====================");
    }
}

