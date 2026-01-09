import  java.util.Scanner;
public  class Reverse_array{
    static void main(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Size of Array:");
        int size= sc.nextInt();
        System.out.println("Enter Array Element:");
        int []arr=new int[size];
        for (int i=0;i<arr.length;i++){
            arr[i]=sc.nextInt();
        }
        System.out.print("Displayed original Array :\n[");
        for(int i=0; i<arr.length; i++){
            System.out.print(arr[i]+" ");
        }
        System.out.print("]");

        int mid =arr.length/2;
        for (int i=0; i<mid; i++){
            int temp = arr[i];
            arr[i]=arr[arr.length-1-i];
            arr[arr.length-1-i] = temp;
        }
        System.out.print("\nReversed Array: \n[");
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
        System.out.print("]");
    }
}
