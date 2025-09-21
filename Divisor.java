  import java.util.*;
 
 class Divisor {
    void findDivisor(int n, int i, TreeSet<Integer> divisor){
        
        if(i > n){
            return ;
        }
           if(n%i==0){
           divisor.add(i);
           }

           findDivisor(n, i+1, divisor);
            }
           }
        
    class DivisorMain{
        public static void main(String args[]){
            Scanner sc = new Scanner(System.in);
            System.out.println("Enter a number: ");
            int n = sc.nextInt();
            TreeSet<Integer> divisor = new TreeSet<>();
            Divisor div1 = new Divisor();
             div1.findDivisor(n, 1 , divisor);
             System.out.println("Divisor of " + n + ":" + divisor);
             System.out.println("Total Divisors: " + divisor.size());
        }
    }
    

