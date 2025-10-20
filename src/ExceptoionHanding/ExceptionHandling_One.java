package ExceptoionHanding;

import java.util.Scanner;

public class ExceptionHandling_One {
      public static void main(String args[]){
         //   int void  = 10 ##It a compile time error


          System.out.println("Connection Establish");
          Scanner sc = new Scanner(System.in);
          System.out.print("Enter A Numerator Number  : ");
          int num = sc.nextInt();
          System.out.print("Enter A  Denominator  Number  : ");
          int den = sc.nextInt();



          try {
              //risky Statement so Inside Try Block

              int res = num / den; //give but time error id den is zero , but we hendel try and catch Block
              System.out.println("Result : " + res);
          }
          catch (Exception e){
              System.out.println("Please Enter Non Zero Denominator");
          }




          System.out.println("Connection Terminated");
      }
}
