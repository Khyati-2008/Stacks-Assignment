import java.util.Scanner;
import java.util.Stack;

public class Ques2 {
    static void main() {
        Scanner sc = new Scanner(System.in);
        String str = sc.next();

        Stack<Character> stack = new Stack();

        String reverse = new String();
        for (int i = 0; i < str.length(); i++) {
            stack.push(str.charAt(i));
        }

        while(!stack.isEmpty()){
            reverse += stack.pop();
        }

        System.out.println(reverse);
    }
}
