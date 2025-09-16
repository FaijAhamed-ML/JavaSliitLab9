
public class IT25101505Lab9Q3 {

    public static int add(int a,int b){
        return a+b;
    }
    public static int multiply(int a,int b){
        return a*b;
    }
    public static int Square(int a){
        return(int) Math.pow(a, 2);
    }
    public static void main(String[] args) {

        int Result1= multiply(3, 4) ;
        int Result2= multiply(5, 7);
        int Result3= add(Result1, Result2);
        int fin1= Square(Result3);
        System.out.println("Result of (3*4+5)^2            : "+fin1);
        int re1=add(4, 7);
        int re2=Square(re1);
        int re3=add(8,3);
        int re4=Square(re3);
        int fin2= add(re2, re4);
        System.out.println("Result of (4+7)^2+(8+3)^2      : "+fin2);
    }
}
