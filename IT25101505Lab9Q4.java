import java.util.Scanner;
public class IT25101505Lab9Q4 {
    public static void main(String[] args) {

        Scanner get= new Scanner(System.in);
        String[] name= new String[5];
        int[] assignmentMark= new int[5];
        int[] examPaperMark= new int[5];
        char[] grade= new char[5];
        double[] finalMark= new double[5];

        for(int i=0; i<name.length; i++){
        System.out.print("\nEnter Name of Student "+i+": ");
        name[i]= get.next();
        System.out.print("Enter Assigment mark (out of 100) for "+name[i]+": ");
        assignmentMark[i]= get.nextInt();
        System.out.print("Enter Exam paper mark (out of 100) for "+name[i]+": ");
        examPaperMark[i]= get.nextInt();
        }

        for(int i=0; i<name.length;i++){
            finalMark[i]= calcFinalMark(assignmentMark[i], examPaperMark[i]);
        }


        for(int i=0; i<name.length;i++){
            grade[i]= findGrade(finalMark[i]);
        }

        System.out.println("\n+-------------------+--------------+-----------+");
        System.out.println("|       Name        |  Final Mark  |   Grade   |");
        System.out.println("+-------------------+--------------+-----------+");

       
        for(int i=0; i<name.length;i++){
            printDetails(name[i], finalMark[i], grade[i]);
            System.out.println("+-------------------+--------------+-----------+");
        }
    }


    public static double calcFinalMark(double assignmentMark,double examPaperMark){

        double FinalGrade=assignmentMark*0.30+examPaperMark*0.70;
        return FinalGrade;
    }

    public static char findGrade(double finalMark) {
        char grade=' ';
        if (finalMark>=75){
             grade='A';
        }else if(60<=finalMark&& finalMark<75){
             grade='B';
        }else if (50<=finalMark && finalMark<60 ) {
             grade='C';
        }else if(finalMark<50){
            grade='F';
        }
        return grade; 
    }

    public static void  printDetails(String namevar1,double finalMark,char gardevar3) {
            String out1="|       "+namevar1+"         |      "+finalMark+"    |     "+gardevar3+"     |";
            System.out.println(out1);  
    }
}
