import java.util.*;
public class calc2 {
        public static void main(String args[]){
                Scanner sc = new Scanner(System.in);
                System.out.println("Enter Operator(+/-)");
                char op = sc.nextLine().charAt(0);
                switch(op){
                        case '+':
                                System.out.println("Enter 1st operand: ");
                                int op1 = sc.nextInt();
                                System.out.println("Enter 2nd operand: ");
                                int op2 = sc.nextInt();
                                System.out.println("Result: " + (op1+op2));
                                break;
                        case '+':
                                System.out.println("Enter 1st operand: ");
                                int op1 = sc.nextInt();
                                System.out.println("Enter 2nd operand: ");
                                int op2 = sc.nextInt();
                                System.out.println("Result: " + (op1+op2));
                                break;

                        case '*':
                                System.out.println("Enter 1st operand: ");
                                op1 = sc.nextInt();
                                System.out.println("Enter 2nd operand: ");
                                op2 = sc.nextInt();
                                System.out.println("Result: " + (op1*op2));
                                break;

                        case '/':
                                System.out.println("Enter 1st operand: ");
                                op1 = sc.nextInt();
                                System.out.println("Enter 2nd operand: ");
                                op2 = sc.nextInt();
                                System.out.println("Result: " + (op1/op2));
                                break;
                        default:
                                System.out.println("Enter a valid Operator");

        }
}
}
