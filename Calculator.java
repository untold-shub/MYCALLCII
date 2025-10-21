import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Calculator implements ActionListener {

    JFrame frame;
    JTextField textField;
    JButton[] numberButtons = new JButton[10];
    JButton[] functionButtons = new JButton[9];
    JButton addButton, subButton, mulButton, divButton;
    JButton decButton, equButton, delButton, clrButton, negButton;
    JPanel panel;

    double num1 = 0, num2 = 0, result = 0;
    char operator;

    Color darkGray = new Color(30, 30, 30);
    Color buttonGray = new Color(70, 70, 70);
    Color operatorOrange = new Color(255, 150, 0);
    Color displayBackground = new Color(50, 50, 50);
    Color displayText = new Color(255, 255, 255);

    Font buttonFont = new Font("Arial", Font.BOLD, 22);
    Font displayFont = new Font("Consolas", Font.BOLD, 36);

    public Calculator() {
        frame = new JFrame("Aesthetic Calculator");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(420, 550);
        frame.setLayout(null);
        frame.getContentPane().setBackground(darkGray);

        textField = new JTextField();
        textField.setBounds(50, 25, 300, 70);
        textField.setEditable(false);
        textField.setFont(displayFont);
        textField.setBackground(displayBackground);
        textField.setForeground(displayText);
        textField.setHorizontalAlignment(JTextField.RIGHT);
        frame.add(textField);

        addButton = new JButton("+");
        subButton = new JButton("-");
        mulButton = new JButton("*");
        divButton = new JButton("/");
        decButton = new JButton(".");
        equButton = new JButton("=");
        delButton = new JButton("Del");
        clrButton = new JButton("AC");
        negButton = new JButton("±");

        functionButtons[0] = addButton;
        functionButtons[1] = subButton;
        functionButtons[2] = mulButton;
        functionButtons[3] = divButton;
        functionButtons[4] = decButton;
        functionButtons[5] = equButton;
        functionButtons[6] = delButton;
        functionButtons[7] = clrButton;
        functionButtons[8] = negButton;

        for (int i = 0; i < 9; i++) {
            functionButtons[i].addActionListener(this);
            functionButtons[i].setFont(buttonFont);
            functionButtons[i].setFocusable(false);
            functionButtons[i].setForeground(Color.WHITE);
            functionButtons[i].setBackground(operatorOrange);

            if (functionButtons[i] == clrButton || functionButtons[i] == delButton || functionButtons[i] == negButton) {
                functionButtons[i].setBackground(new Color(100, 100, 100));
            }
        }

        for (int i = 0; i < 10; i++) {
            numberButtons[i] = new JButton(String.valueOf(i));
            numberButtons[i].addActionListener(this);
            numberButtons[i].setFont(buttonFont);
            numberButtons[i].setFocusable(false);
            numberButtons[i].setForeground(Color.WHITE);
            numberButtons[i].setBackground(buttonGray);
        }

        negButton.setBounds(50, 430, 100, 50);
        delButton.setBounds(150, 430, 100, 50);
        clrButton.setBounds(250, 430, 100, 50);

        panel = new JPanel();
        panel.setBounds(50, 110, 300, 300);
        panel.setLayout(new GridLayout(4, 4, 10, 10));
        panel.setBackground(darkGray);

        panel.add(numberButtons[7]);
        panel.add(numberButtons[8]);
        panel.add(numberButtons[9]);
        panel.add(divButton);

        panel.add(numberButtons[4]);
        panel.add(numberButtons[5]);
        panel.add(numberButtons[6]);
        panel.add(mulButton);

        panel.add(numberButtons[1]);
        panel.add(numberButtons[2]);
        panel.add(numberButtons[3]);
        panel.add(subButton);

        panel.add(decButton);
        panel.add(numberButtons[0]);
        panel.add(equButton);
        panel.add(addButton);

        frame.add(panel);
        frame.add(delButton);
        frame.add(clrButton);
        frame.add(negButton);
        frame.setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        for (int i = 0; i < 10; i++) {
            if (e.getSource() == numberButtons[i]) {
                textField.setText(textField.getText().concat(String.valueOf(i)));
            }
        }

        if (e.getSource() == decButton) {
            if (!textField.getText().contains(".")) {
                textField.setText(textField.getText().concat("."));
            }
        }

        if (e.getSource() == addButton || e.getSource() == subButton ||
            e.getSource() == mulButton || e.getSource() == divButton) {

            try {
                num1 = Double.parseDouble(textField.getText());
                textField.setText("");
            } catch (NumberFormatException ex) {
                return;
            }

            if (e.getSource() == addButton) operator = '+';
            else if (e.getSource() == subButton) operator = '-';
            else if (e.getSource() == mulButton) operator = '*';
            else if (e.getSource() == divButton) operator = '/';
        }

        if (e.getSource() == equButton) {
            try {
                num2 = Double.parseDouble(textField.getText());
            } catch (NumberFormatException ex) {
                return;
            }

            switch (operator) {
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
                    if (num2 == 0) {
                        textField.setText("Error");
                        return;
                    }
                    result = num1 / num2;
                    break;
            }

            String resultStr = String.valueOf(result);
            if (resultStr.endsWith(".0")) {
                resultStr = resultStr.substring(0, resultStr.length() - 2);
            }
            textField.setText(resultStr);
            num1 = result;
        }

        if (e.getSource() == clrButton) {
            textField.setText("");
            num1 = 0;
            num2 = 0;
            result = 0;
            operator = ' ';
        }

        if (e.getSource() == delButton) {
            String string = textField.getText();
            if (string.length() > 0 && !string.equals("Error")) {
                textField.setText(string.substring(0, string.length() - 1));
            }
        }

        if (e.getSource() == negButton) {
            try {
                double temp = Double.parseDouble(textField.getText());
                temp *= -1;
                textField.setText(String.valueOf(temp));
            } catch (NumberFormatException ex) {
            }
        }
    }

    public static void main(String[] args) {
        new Calculator();
    }
}