package basics.basicArray;
public class SumOfArrayElements {
    public static int sum(int[] arr , int n) {
        int sum = 0;
        for(int i=0;i<n;i++){
            sum += arr[i];
        }
        return sum;
    }  

    public static void main(String[] args) {
        int[] arr = {1,2,3,5};
        int result = sum(arr, 4);
        System.out.println(result);
    }
}
