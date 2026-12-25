import java.util.Scanner;
import java.util.Stack;

public class Ques5 {
    static void main() {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        String[] oper = new String[n];
        for (int i = 0; i < n; i++) {
            oper[i] = sc.next();
        }

        Stack<Integer> stack = new Stack<>();

        for (int i = 0; i < n; i++) {
            String str = oper[i];
            switch (str){
                case "C":
                    stack.pop();
                    break;
                case "D":
                    stack.push(stack.peek() * 2);
                    break;
                case "+":
                    int num1 = stack.pop();
                    int num2 = stack.pop();
                    stack.push(num2);
                    stack.push(num1);
                    stack.push(num1 + num2);
                    break;
                default:
                    int num = Integer.parseInt(str);
                    stack.push(num);
            }
        }

        int sum = 0;
        while (!stack.isEmpty()){
            sum += stack.pop();
        }

        System.out.println(sum);
    }
}
