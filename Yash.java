import java.util.*;
public class Yash{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int m=n;
        int sum=0;  
        while(n>0){
            int digit=n%10;
            sum=sum*10+digit;
            n=n/10;
        }
        System.out.println(sum);
        System.out.println(n);
        if(sum==m){
            System.out.println("True");
             }else{
                System.out.println("False");
             }
    }
}