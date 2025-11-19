import java.util.Arrays;
public class eoelements {
    public static void main(String[] args) {
        int arr[]={1,2,3,4,5,6,7,8,9};
        System.out.println(Arrays.toString(arr));
        for(int i=0;i<arr.length;i++){
            if(i%2!=0){
                arr[i]*=2;
            }else{
                arr[i]+=10;
            }
        }
        System.out.println( Arrays.toString(arr));
    }
}
