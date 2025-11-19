import java.util.*;
public class duplicates {
    public static void main(String[] args) {
		int arr[]={4,5,6,4,5,3,4,5,2,7,5,8,1,2,9};
		Arrays.sort(arr);
		int res[]= new int[arr.length];
		int k=0;
		for(int i=0;i<arr.length-1;i++){
		    if(arr[i]!=arr[i+1]){
		    res[k++]=arr[i];
		}
	}
	if(arr[arr.length-1]!=arr[arr.length-2]){
	    res[k++]=arr[arr.length-1];
	}
	System.out.print(Arrays.toString(Arrays.copyOf(res,k)));
}
}
