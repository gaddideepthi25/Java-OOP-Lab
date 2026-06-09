import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class SimpleCalculator extends JFrame implements ActionListener
{
    JTextField textField;
    double num1, num2, result;
    char operator;

    public SimpleCalculator()
    {
        setLayout(new BorderLayout());

        textField = new JTextField();
        textField.setEditable(false);
        add(textField, BorderLayout.NORTH);

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(4, 4, 5, 5));

        String[] buttons = {
            "7", "8", "9", "+",
            "4", "5", "6", "-",
            "1", "2", "3", "*",
            "0", "/", "=", "C"
        };

        for (String label : buttons)
        {
            JButton button = new JButton(label);
            button.addActionListener(this);
            panel.add(button);
        }

        add(panel, BorderLayout.CENTER);

        setTitle("Simple Calculator");
        setSize(300, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e)
    {
        String input = e.getActionCommand();

        try
        {
            if (Character.isDigit(input.charAt(0)))
            {
                textField.setText(textField.getText() + input);
            }
            else if (input.equals("C"))
            {
                textField.setText("");
                num1 = num2 = result = 0;
            }
            else if (input.equals("="))
            {
                num2 = Double.parseDouble(textField.getText());

                switch (operator)
                {
                    case '+':
                        result = num1 + num2;
                        break;

                    case '-':
                        result = num1 - num2;
                        break;

                    case '*':
                        result = num1 * num2;
                        break;

                    case '/':
                        if (num2 == 0)
                        {
                            textField.setText("Cannot divide by 0");
                            return;
                        }
                        result = num1 / num2;
                        break;
                }

                textField.setText(String.valueOf(result));
            }
            else
            {
                num1 = Double.parseDouble(textField.getText());
                operator = input.charAt(0);
                textField.setText("");
            }
        }
        catch (Exception ex)
        {
            textField.setText("Error");
        }
    }

    public static void main(String[] args)
    {
        new SimpleCalculator();
    }
}