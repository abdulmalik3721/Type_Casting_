import java.util.Scanner;
public class Main{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        Demo demo = new Demo();
        System.out.println("Enter the number in double: ");
        double num=sc.nextDouble();

        demo.TypeCasting(num);
    }
}