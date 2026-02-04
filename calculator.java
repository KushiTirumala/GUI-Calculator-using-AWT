import java.awt.*;
import java.awt.event.*;

public class CalculatorAWT extends Frame implements ActionListener {
    TextField display;
    String operator = "";
    double num1 = 0, num2 = 0;

    public CalculatorAWT() {
        // Frame setup
        setTitle("AWT Calculator");
        setSize(300, 400);
        setLayout(new BorderLayout());

        // Display
        display = new TextField();
        display.setEditable(false);
        add(display, BorderLayout.NORTH);

        // Panel for buttons
        Panel panel = new Panel();
        panel.setLayout(new GridLayout(4, 4, 5, 5));

        // Buttons
        String[] buttons = {
            "7","8","9","/",
            "4","5","6","*",
            "1","2","3","-",
            "0",".","=","+"
        };

        for (String b : buttons) {
            Button btn = new Button(b);
            btn.addActionListener(this);
            panel.add(btn);
        }

        add(panel, BorderLayout.CENTER);

        // Close window
        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent we) {
                System.exit(0);
            }
        });

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String command = e.getActionCommand();

        try {
            switch (command) {
                case "+":
                case "-":
                case "*":
                case "/":
                    num1 = Double.parseDouble(display.getText());
                    operator = command;
                    display.setText("");
                    break;
                case "=":
                    num2 = Double.parseDouble(display.getText());
                    double result = 0;
                    switch (operator) {
                        case "+" -> result = num1 + num2;
                        case "-" -> result = num1 - num2;
                        case "*" -> result = num1 * num2;
                        case "/" -> result = num1 / num2;
                    }
                    display.setText(String.valueOf(result));
                    break;
                default:
                    display.setText(display.getText() + command);
                    break;
            }
        } catch (Exception ex) {
            display.setText("Error");
        }
    }

    public static void main(String[] args) {
        new CalculatorAWT();
    }
}
