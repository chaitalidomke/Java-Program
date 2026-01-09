import java.util.Scanner;

public class student {
    void p(float a)
    {
        if (a >= 90) {;
        System.out.println("pass");
    }
       else if(a<90 && a>=70)
    {
        System.out.println("grade B");
    }
       else if (a<70 && a>=50)
    {
        System.out.println("Grade C");
    }
       else if (a<50 && a>=35)
    {
        System.out.println("Grade D");
    }
       else
       {
            System.out.println("Fail");
        }

}
    public static void main(String[] args){
        Scanner sc =new Scanner (System.in);
        System.out.println("Enter the marks:");
        float a = sc.nextFloat();
       student s=new student();
       s.p(a);



    }

}
