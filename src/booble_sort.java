import java.util.Arrays;
public class booble_sort {
    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5};
        booble(arr);
        System.out.println(Arrays.toString(arr));


    }
    static void booble(int[] arr) {
        boolean assum;
        for (int i = 0; i < arr.length; i++) {
            assum = false;
            for (int j = 1; j < arr.length - i; j++) {
                if(arr[j] < arr[j-1]){
                    int temp = arr[j];
                    arr[j] = arr[j-1] ;
                    arr[j-1] = temp ;
                    assum = true ;
                }
            }
            if(assum==false){
                break;
            }
        }
    }
}
