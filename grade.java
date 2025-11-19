import java.util.Scanner;

public class grade {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int marks= sc.nextInt();
        if(marks>=91&&marks<=100){
        System.out.println("Grade O");
    }
    else if(marks>=81&&marks<=90){
        System.out.println("Grade A");
    }
     else if(marks>=71&&marks<=80){
        System.out.println("Grade B");
    }
     else if(marks>=61&&marks<=70){
        System.out.println("Grade C");
    } 
    else if(marks>=51&&marks<=60){
        System.out.println("Grade D");
    }
     else if(marks>=36&&marks<=50){
        System.out.println("Grade E");
    }
      else if(marks>=0&&marks<=35){
        System.out.println("Fail");
    }
    else{
        System.out.println("invalid");
    }
    }
    
}
