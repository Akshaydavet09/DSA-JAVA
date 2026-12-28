public class BestTimeToBuyAndSellStock {
    public static int BestTimeToBuyAndSellStock(int arr[]) {
        int leftIdx=0, rightIdx=0;
        int maxProfit = 0;
        for (int i = 0; i < arr.length - 1; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                int profit = arr[j] - arr[i];
                if (profit > 0 && profit > maxProfit) {
                    leftIdx = i;
                    rightIdx = j;
                    maxProfit = profit;
                }
            }
        }
        if (maxProfit > 0) {
            System.out.println(leftIdx);
            System.out.println(rightIdx);
            return maxProfit;
        }
        return -1;
    }
    public static int bestTimeOptimized(int arr[]){
        int minimumBuyingPrice = Integer.MAX_VALUE;
        int minIdx = 0;
        int maximumSellingPrice = Integer.MIN_VALUE;
        int maxIdx = 0;
        for(int i=1; i<arr.length; i++){
            if(arr[i-1] < minimumBuyingPrice){
                minimumBuyingPrice = arr[i-1]; 
                minIdx = i-1;
            }
            if(arr[i] > maximumSellingPrice){
                maximumSellingPrice = arr[i];
                maxIdx = i;
            }
        }
        int maxProfit = (maximumSellingPrice - minimumBuyingPrice) > 0 ? maximumSellingPrice - minimumBuyingPrice : -1;
        System.out.println("Minimum price of share day at Index: "+ minIdx);
        System.out.println("Maximum price of share day at Index: "+ maxIdx);
        return maxProfit;
    }
    public static void main(String[] args) {
        int arr[] = { 7, 1, 5, 3, 6, 4, 1, 9};
        System.out.println(BestTimeToBuyAndSellStock(arr));
        System.out.println(bestTimeOptimized(arr));
    }
}
// max = sell 
// min = buy if 7
// profit > if 


    