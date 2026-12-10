import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Calculator extends JFrame implements ActionListener {

JTextField display;
 JButton[] buttons;

String[] names = {
"1", "2", "3", "Clear",
"4", "5", "6", "=",
"7", "8", "9", "0",
"+", "-", "*", "/"
    };

 double num1, num2, result;
String operator = "";

 public Calculator() {

setTitle("Java Calculator");
setSize(350, 450);
 setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
 setLayout(new BorderLayout());

display = new JTextField("0");
 display.setFont(new Font("Arial", Font.BOLD, 25));
display.setEditable(false);
add(display, BorderLayout.NORTH);
JPanel panel = new JPanel();
panel.setLayout(new GridLayout(4, 4, 5, 5));

buttons = new JButton[16];
for (int i = 0; i < 16; i++) {
buttons[i] = new JButton(names[i]);
buttons[i].setFont(new Font("Arial", Font.BOLD, 20));
buttons[i].addActionListener(this);
panel.add(buttons[i]);
}

add(panel, BorderLayout.CENTER);
setVisible(true);
    }

public void actionPerformed(ActionEvent e) {

String value = e.getActionCommand();

if (value.equals("Clear")) {
display.setText("");
num1 = 0;
num2 = 0;
operator = "";
        }

else if (value.equals("+") || value.equals("-")|| value.equals("*") || value.equals("/")) {

num1 = Double.parseDouble(display.getText());
operator = value;
display.setText("");
        }

else if (value.equals("=")) {
num2 = Double.parseDouble(display.getText());

if (operator.equals("+"))
result = num1 + num2;
else if (operator.equals("-"))
result = num1 - num2;

else if (operator.equals("*"))
result = num1 * num2;

else if (operator.equals("/")) {
if (num2 == 0) {
display.setText("Cannot divide by zero");
return;
}
result = num1 / num2;
}

if (result == (long) result) {
display.setText(String.valueOf((long) result));
} else { 
display.setText(String.valueOf(result));
}
}else {
if (display.getText().equals("0")) {
    display.setText(value);
}else{
    display.setText(display.getText() + value);
}
}
    }
public static void main(String[] args) {
        new Calculator();
    }
}
