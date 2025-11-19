import java.util.*;

class Even {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);//input 
        System.out.print("Enter the Number:");//to enter the no.
        int n=sc.nextInt();
        if(n%2==0){
            System.out.println(n/2);
        }
        else{
            System.out.println(n*2);
        }
    }
    
}
