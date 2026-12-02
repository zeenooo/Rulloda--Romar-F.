 import javax.swing.JOptionPane;
public class Demo2.JavaProgram {
    public static void main(String[] args) {
        int num1, num2;
        num1 = Integer.parseInt(JOptionPane.showInputDialog("Enter first number:"));
        num2 = Integer.parseInt(JOptionPane.showInputDialog("Enter second number:"));
        add(num1, num2);
        
    }
    public static void add(int a, int b) {
        int sum;
        sum = a + b;
        JOptionPane.showMessageDialog(null, a + " + " + b + " = " + sum);
    }
    
}
