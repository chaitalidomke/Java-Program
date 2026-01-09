import java.util.Scanner;
public class RemoveZero {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        String a = sc.nextLine();
        int i = 0;
        while (i < a.length() && a.charAt(i) == '0') {
            i++;
        }
        if (i == a.length()) {
            System.out.println("number: 0");
        } else {
            System.out.println("number: " + a.substring(i));
        }
        sc.close();
    }
}
