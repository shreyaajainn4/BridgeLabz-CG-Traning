
public class StockProfit {
    public static void main(String[] args) {
        int[] prices={70,15,50,30,65,40};
        int minPrice=prices[0];
        int maxProfit=0;
        int buyPrice=0;
        int sellPrice=0;
        for (int i=1;i<prices.length;i++) {
            //today's possible profit
            int profit=prices[i]-minPrice;
            // maximum profit
            if (profit>maxProfit) {
                maxProfit=profit;
                buyPrice=minPrice;
                sellPrice=prices[i];
            }
            // minimum buying price
            if (prices[i]<minPrice) {
                minPrice=prices[i];
            }
        }
        System.out.println("Best Trade Profit:Rs "+maxProfit
                + " (Buy @ Rs " + buyPrice
                + ", Sell @ Rs " + sellPrice + ")");
    }
}
