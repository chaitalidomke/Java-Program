import java.util.Scanner;
public class prime_number {
        int count = 0;

        int checkPrime(int n){
            int i = 2;   // moved i inside so it resets each call

            if(n <= 1){
                return 1; // 0,1 prime nahi hote
            }

            while(i <= n / 2){
                if(n % i == 0){
                    count = 1; // divisible mila toh non-prime
                    break;
                }
                i++;
            }
            return count;
        }

        public static void main(String[] args){
            Scanner sc = new Scanner(System.in);
            System.out.println("Enter the number to check:");
            int num = sc.nextInt();

            prime_number cp = new prime_number();
            int result = cp.checkPrime(num);

            if(result == 1){
                System.out.println(num + " is NOT Prime Number.");
            } else {
                System.out.println(num + " is Prime Number.");
            }
        }
    }


