package week4_demo;
import java.util.Scanner;

public class getinput {
    static Scanner input = new Scanner(System.in);
    //declared it as a global variable
    //  so that it can be used in any method of this class
public static void main() {
    // standard way of giving an input and an output
    //Scanner sc/scanner
    // Scanner input = new Scanner(System.in);

    String name = input.nextLine();
    int numbers = input.nextInt();
    double balance = input.nextDouble();
    boolean flag = input.nextBoolean();
    // accessing all of this is done after creating
    //  the object of scanner class
    // next reads just the 1st batch of inputs and 
    // discards what is after the space.
    // nextLine - reads also after space
    int num = Integer.parseInt(input.nextLine());
    double num1 = Double.parseDouble(input.nextLine());
    System.out.println(name);
   
}
public static void getValue(){
    String name = input.nextLine();
    int i;
    for( i = 0; i < 5; i++){
        int x = 25;
    }
System.out.println(name);
System.out.println(i);
}
}
