import java.util.Arrays;

public class SelectionSort {
    public static void main(String[] args) {
        int[] arr = {1,-52,888,-2,-55555};
        SelectoinSort(arr);
        System.out.println(Arrays.toString(arr));

    }
    static  void SelectoinSort(int[] arr){
        for (int i = 0 ; i < arr.length;i++){
            int last = arr.length - 1 - i ;
            int first = 0 ;
            int max = maxelement(arr,0,last);
            swap(arr,max,last);


        }
    }
    static int maxelement(int[] arr , int start , int end){
        int max = start;
        for(int i = start; i <=end ; i++)
        {
            if(arr[i] > arr[max])
            {
                max = i ;
            }
        }
        return max;

    }
    static void swap(int[] arr , int max , int end)
    {
        int temp = arr[max] ;

        arr[max] = arr[end];
        arr[end] = temp;
    }
}
