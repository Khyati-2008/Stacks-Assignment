import java.util.Scanner;
import java.util.Stack;

public class Ques4 {
    static void main() {
        Scanner sc = new Scanner(System.in);
        String str = sc.next();

        Stack<Character> stack = new Stack<>();
        for (int i = 0; i < str.length(); i++) {
            if(!stack.isEmpty() && stack.peek() == str.charAt(i)){
                stack.pop();
            }
            else{
                stack.push(str.charAt(i));
            }
        }

        String ans = new String();
        while(!stack.isEmpty()){
            ans += stack.pop();
        }

        System.out.println(ans);
    }
}
