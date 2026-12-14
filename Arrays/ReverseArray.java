public class ReverseArray {
    public static void ReverseArray(int arr[]){
        for(int i=0; i<arr.length/2; i++){
            int temp = arr[i];
            arr[i] = arr[arr.length-1-i];
            arr[arr.length-1-i] = temp;
        }
    }
    public static void main(String[]args){
        int arr[] = {5, 4, 3, 2, 1};
        for(int i=0; i<arr.length; i++){
            System.out.print(arr[i]);
        }
        System.out.println();
        ReverseArray(arr);
        for(int i=0; i<arr.length; i++){
            System.out.print(arr[i]);
        }

    }
}
