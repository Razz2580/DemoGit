import java.util.Scanner;

public class Example {


    public static void main(String args[]){


        Scanner sc =new Scanner(System.in);
        System.out.println("ENTRE FIRST NAME:");

        String firstname= sc.next();
        System.out.println("ENTRE SECOND NAME");
        String secondname =sc.next();
        System.out.println(firstname+secondname);
        System.out.println("ENTRE YOUR AGE:");
        int age =sc.nextInt();
        System.out.println("ENTRE YOUR WEIGHT:");
        float weight= sc.nextFloat();
        System.out.println("Age:"+(age) + (weight));
    }
}
