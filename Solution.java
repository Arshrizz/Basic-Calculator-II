import java.util.Scanner;
import java.util.Stack;
class Solution 
{   
  public int calculate(String s)
  {
    if (s == null || s.isEmpty()) 
      return 0;
    Stack<Integer> h = new Stack<>();
    int cn = 0;
    char o = '+'; 
    for (int i = 0; i < s.length(); i++) 
    {
      char ch = s.charAt(i);
      if (Character.isDigit(ch)) 
        cn = (cn * 10) + (ch - '0');
      if (!Character.isDigit(ch) && !Character.isWhitespace(ch) || i == s.length() - 1) 
      {
        if (o == '-') 
          h.push(-cn);
        else if (o == '+') 
          h.push(cn);
        else if (o == '*') 
          h.push(h.pop() * cn);
        else if (o == '/') 
          h.push(h.pop() / cn);
        o = ch;
        cn = 0;
      }
    }
    int result = 0;
    while (!h.isEmpty()) 
      result += h.pop();
    return result;
  }
  public static void main(String args[]) 
  {
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter a mathematical expression (e.g., 3+5 / 2):");
    String s = sc.nextLine();
    Solution sol = new Solution();
    System.out.println("Input: \"" + s + "\", Output: " + sol.calculate(s));
    sc.close();
  }
}
