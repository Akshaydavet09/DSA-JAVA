public class TrappingRainWater {
    public static int trappedWater(int arr[]) {
        int water = 0;
        for (int i = 1; i < arr.length - 1; i++) {
            int leftBiggest = Integer.MIN_VALUE, rightBiggest = Integer.MIN_VALUE, smaller;
            // leftTraverseLoop
            for (int j = i - 1; j >= 0; j--) {
                if (arr[j] > leftBiggest)
                    leftBiggest = arr[j];
            }

            // rightTraverseLoop
            for (int k = i + 1; k < arr.length; k++) {
                if (arr[k] > rightBiggest)
                    rightBiggest = arr[k];
            }

            // biggest
            if (leftBiggest >= rightBiggest) {
                smaller = rightBiggest;
            } else {
                smaller = leftBiggest;
            }
            water += (smaller - arr[i]) > 0 ? smaller - arr[i] : 0;
        }

        return water;
    }

    public static int trappedWaterOptimized(int arr[]) {
        int leftArr[] = new int[arr.length];
        int rightArr[] = new int[arr.length];
        int water = 0;
        for (int i = 0; i < arr.length; i++) {
            int leftBiggest = Integer.MIN_VALUE;
            int rightBiggest = Integer.MIN_VALUE;
            for (int j = i; j >= 0; j--) {
                if (arr[j] > leftBiggest) {
                    leftBiggest = arr[j];
                }
            }
            for(int k = i; k<arr.length; k++){
                if(arr[k]>rightBiggest){
                    rightBiggest = arr[k];
                }
            }
            leftArr[i] = leftBiggest;
            rightArr[i] = rightBiggest;
        }
        for(int i = 0; i<arr.length; i++){
            int smaller;
            if(leftArr[i]>=rightArr[i]){
                smaller = rightArr[i];
            }
            else{
                smaller = leftArr[i];
            }
            water += smaller-arr[i] >0 ? smaller-arr[i] : 0;
        }
        return water;
    }
    public static int originalTrappedWater(int arr[]){
        int leftMax[] = new int[arr.length];
        int rightMax[] = new int[arr.length];
        int water = 0;
        leftMax[0] = arr[0];
        for(int i=1; i<arr.length; i++){
            leftMax[i] = Math.max(arr[i], leftMax[i-1]);
        }
        rightMax[arr.length-1] = arr[arr.length-1];
        for(int i=arr.length-2; i>=0; i--){
            rightMax[i] = Math.max(rightMax[i+1], arr[i]);
        } 
        for(int i=1; i<arr.length-1; i++){
            water += Math.min(rightMax[i], leftMax[i]) - arr[i] > 0 ? Math.min(rightMax[i], leftMax[i]) - arr[i] : 0;
        }
        return water;
    }
    public static void main(String[] args) {
        int myArr[] = { 4, 2, 3, 0, 6 };
        System.out.println(trappedWaterOptimized(myArr));
        System.out.println(trappedWater(myArr));
        System.out.println(originalTrappedWater(myArr));
    }

}
