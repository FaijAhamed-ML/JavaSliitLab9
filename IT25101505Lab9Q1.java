import java.util.Scanner;
public class IT25101505Lab9Q1 {
    public static void main(String[] args) {
         Scanner get=new Scanner(System.in);

        System.out.print("Enter value a: ");
        double a= get.nextDouble();
        System.out.print("Eneter value b: ");
        double b= get.nextDouble();
        System.out.print("Eneter value c: ");
        double c= get.nextDouble();


        //culculation part for find answer
        double x1Up=(-1*b)+Math.sqrt(Math.pow(b,2)-4*a*c);
        double x1Dn=2*a;
        double x1=x1Up/x1Dn;

        double x2Up=(-1*b)-Math.sqrt(Math.pow(b,2)-4*a*c);
        double x2Dn=2*a;
        double x2=x2Up/x2Dn;

        System.out.print("\nRoots are real and different :");
        System.out.printf("\nRoot 1: %.2f", x1);
        System.out.printf("\nRoot 2: %.2f", x2);
    }
}