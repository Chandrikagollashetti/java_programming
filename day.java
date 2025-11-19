import java.util.Scanner;

public class day {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt(); 
        int year=n/365;
        int rd1=n%365;
        int month=rd1/30;
        int rd2=rd1%30;
        int weeks=rd2/7;
        int days=rd2%7;
        System.out.println("year:"+year);
        System.out.println("month:"+month);
        System.out.println("weeks:"+weeks);
        System.out.println("days:"+days);
         
    }
}
