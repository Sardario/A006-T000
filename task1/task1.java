import java.util.*;
public class Main {
    static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        //int n = sc.nextInt();
        //System.out.println((n / 10) % 10 );
         int n = 5;
         int best = sc.nextInt();

         for(int i = 1; i < n; i++) {
             int x = sc.nextInt();
             int d1 = x - 50;
             if(d1<0){
                 d1 = -d1;
             }
             int d2 = best - 50;
             if(d2 < 0){
                 d2= -d2;
             }
             if(d1  < d2){
                 best = x;
             }else if(d1 == d2 && x < best){
                 best = x;
             }

         }
        System.out.println(best);
    }
}
