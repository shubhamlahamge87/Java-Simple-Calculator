import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class SimpleCalculator extends JFrame implements ActionListener {

    JTextField t1, t2, result;
    JButton add, sub, mul, div, clear;

    SimpleCalculator() {
        setTitle("Simple Calculator");
        setSize(400, 350);
        setLayout(new GridLayout(6, 2, 10, 10));

        JLabel l1 = new JLabel("Enter First Number:");
        JLabel l2 = new JLabel("Enter Second Number:");
        JLabel l3 = new JLabel("Result:");

        t1 = new JTextField();
        t2 = new JTextField();
        result = new JTextField();
        result.setEditable(false);

        add = new JButton("Addition (+)");
        sub = new JButton("Subtraction (-)");
        mul = new JButton("Multiplication (*)");
        div = new JButton("Division (/)");
        clear = new JButton("Clear");

        add(l1);
        add(t1);
        add(l2);
        add(t2);
        add(l3);
        add(result);

        add(add);
        add(sub);
        add(mul);
        add(div);
        add(clear);

        add.addActionListener(this);
        sub.addActionListener(this);
        mul.addActionListener(this);
        div.addActionListener(this);
        clear.addActionListener(this);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {

        try {
            double a = Double.parseDouble(t1.getText());
            double b = Double.parseDouble(t2.getText());
            double ans = 0;

            if (e.getSource() == add) {
                ans = a + b;
            }
            else if (e.getSource() == sub) {
                ans = a - b;
            }
            else if (e.getSource() == mul) {
                ans = a * b;
            }
            else if (e.getSource() == div) {

                if (b == 0) {
                    JOptionPane.showMessageDialog(this,
                            "Cannot divide by zero!");
                    return;
                }

                ans = a / b;
            }
            else if (e.getSource() == clear) {
                t1.setText("");
                t2.setText("");
                result.setText("");
                return;
            }

            result.setText(String.valueOf(ans));

        }
        catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this,
                    "Please enter valid numbers!");
        }
    }

    public static void main(String[] args) {
        new SimpleCalculator();
    }
}