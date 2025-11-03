import java.util.*;

public class Main{

    public static void countDigits(int n){
    int count=0;
    int newDig=0;

        while(n>0){
            int lastDig = n%10;
            System.out.println(lastDig);

            count++;
            n=n/10;
            newDig = (newDig*10) + lastDig;
        }
        System.out.println(count);   
        System.out.println(newDig);     
    }
    public static void main(String[] args){
        int n = 7789;
        countDigits(n);

    }
}