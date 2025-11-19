import java.util.*;
public class max {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        int b=sc.nextInt();
        int c=sc.nextInt();
        int d=sc.nextInt();
        System.out.println(Math.max(Math.max(a,b),c) + Math.max(Math.max(a,b),d) + Math.max(Math.max(c,d),a));

    }
}
