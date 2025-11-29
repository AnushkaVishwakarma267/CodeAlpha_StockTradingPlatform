public class Position{     

    private Stock stock;
    private int quantity;
    private double avgPrice;  // average price at which shares were bought

    public Position(Stock stock, int quantity, double avgPrice) {
        this.stock = stock;
        this.quantity = quantity;
        this.avgPrice = avgPrice;
    }

    public Stock getStock() {
        return stock;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getAvgPrice() {
        return avgPrice;
    }

    public void addShares(int qty, double pricePerShare) {
        double totalCost = this.avgPrice * this.quantity + pricePerShare * qty;
        this.quantity += qty;
        this.avgPrice = totalCost / this.quantity;
    }

    public void removeShares(int qty) {
        if (qty > quantity) {
            throw new IllegalArgumentException("Not enough shares to sell");
        }
        this.quantity -= qty;
    }

    public double marketValue() {
        return quantity * stock.getPrice();
    }

    public double unrealizedPL() {
        return (stock.getPrice() - avgPrice) * quantity;
    }

    @Override
    public String toString() {
        return stock.getSymbol() + ": qty=" + quantity
            + ", avgBuyPrice=" + String.format("%.2f", avgPrice)
            + ", currentPrice=" + String.format("%.2f", stock.getPrice());
    } {
    
}
}
