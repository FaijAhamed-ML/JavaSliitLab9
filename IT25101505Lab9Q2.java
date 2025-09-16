import java.util.Scanner;
public class IT25101505Lab9Q2 {
    public static void main(String[] args) {
        Scanner get= new Scanner(System.in);
        System.out.print("Eneter the radius of circle: ");
        double RadOfCir= get.nextDouble();

        double AreaOfCir= circleArea(RadOfCir);

        System.out.println("The area of the circle with radius "+RadOfCir+" is : "+AreaOfCir);

    }
    public static double circleArea(double radius) {
        return Math.PI * Math.pow(radius,2);
    }
}
