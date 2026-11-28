class Solution {
    public int maxProfit(int[] prices) {
        int profit =0;
        for(int i=0;i<prices.length-1;i++)
        {
            for(int j=i+1;j<prices.length;j++)
            {   int sub = prices[j]-prices[i];
                if(prices[i]<prices[j]&&sub>profit)
                {
                    profit=sub;
                }
            }
        }
        return profit;
    }
}
