import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.util.ArrayList;
import static javax.swing.JOptionPane.showMessageDialog;

public class MainWindow extends JFrame implements ActionListener {
    Font calculatorFont = new Font("Monospaced", Font.BOLD, 28);
    JTextField inputField = new JTextField();
    RobotClass robot;

    {
        try {
            robot = new RobotClass();
        } catch (AWTException e) {
            throw new RuntimeException(e);
        }
    }

    Character[] symbolTable = {'+','-','x','='};

    public MainWindow() {
        this.setTitle("Kalkalator");
        this.setSize(400, 640);
        this.getContentPane().setBackground(Color.white);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLayout(null);
        this.setLocationRelativeTo(null);

        inputField.setFont(calculatorFont);
        inputField.setEditable(false);
        inputField.setBounds(20,0,300,70);

        JButton przyciskPlus = new JButton();
        przyciskPlus.addActionListener(this);
        przyciskPlus.setText("+");
        przyciskPlus.setFont(calculatorFont);
        przyciskPlus.setBounds(300, 300, 70, 70);

        JButton przyciskMinus = new JButton();
        przyciskMinus.addActionListener(this);
        przyciskMinus.setText("-");
        przyciskMinus.setFont(calculatorFont);
        przyciskMinus.setBounds(300, 200, 70, 70);

        JButton przyciskMnozenia = new JButton();
        przyciskMnozenia.addActionListener(this);
        przyciskMnozenia.setText("x");
        przyciskMnozenia.setFont(calculatorFont);
        przyciskMnozenia.setBounds(300, 100, 70, 70);

        JButton przyciskSprawdz = new JButton();
        przyciskSprawdz.addActionListener(this);
        przyciskSprawdz.setText("=");
        przyciskSprawdz.setFont(calculatorFont);
        przyciskSprawdz.setBounds(300, 400, 70, 70);

        JButton przyciskReset = new JButton();
        przyciskReset.addActionListener(this);
        przyciskReset.setText("c");
        przyciskReset.setFont(calculatorFont);
        przyciskReset.setBounds(200, 400, 70, 70);

        JButton przycisk7 = new JButton();
        przycisk7.addActionListener(this);
        przycisk7.setText("7");
        przycisk7.setFont(calculatorFont);
        przycisk7.setBounds(10, 100, 70, 70);

        JButton przycisk8 = new JButton();
        przycisk8.addActionListener(this);
        przycisk8.setText("8");
        przycisk8.setFont(calculatorFont);
        przycisk8.setBounds(100, 100, 70, 70);

        JButton przycisk9 = new JButton();
        przycisk9.addActionListener(this);
        przycisk9.setText("9");
        przycisk9.setFont(calculatorFont);
        przycisk9.setBounds(200, 100, 70, 70);

        JButton przycisk4 = new JButton();
        przycisk4.addActionListener(this);
        przycisk4.setText("4");
        przycisk4.setFont(calculatorFont);
        przycisk4.setBounds(10, 200, 70, 70);

        JButton przycisk5 = new JButton();
        przycisk5.addActionListener(this);
        przycisk5.setText("5");
        przycisk5.setFont(calculatorFont);
        przycisk5.setBounds(100, 200, 70, 70);

        JButton przycisk6 = new JButton();
        przycisk6.addActionListener(this);
        przycisk6.setText("6");
        przycisk6.setFont(calculatorFont);
        przycisk6.setBounds(200, 200, 70, 70);

        JButton przycisk1 = new JButton();
        przycisk1.addActionListener(this);
        przycisk1.setText("1");
        przycisk1.setFont(calculatorFont);
        przycisk1.setBounds(10, 300, 70, 70);

        JButton przycisk2 = new JButton();
        przycisk2.addActionListener(this);
        przycisk2.setText("2");
        przycisk2.setFont(calculatorFont);
        przycisk2.setBounds(100, 300, 70, 70);

        JButton przycisk3 = new JButton();
        przycisk3.addActionListener(this);
        przycisk3.setText("3");
        przycisk3.setFont(calculatorFont);
        przycisk3.setBounds(200, 300, 70, 70);

        JButton przycisk0 = new JButton();
        przycisk0.addActionListener(this);
        przycisk0.setText("0");
        przycisk0.setFont(calculatorFont);
        przycisk0.setBounds(100, 400, 70, 70);

        this.add(inputField);
        this.add(przyciskPlus);
        this.add(przyciskMinus);
        this.add(przyciskMnozenia);
        this.add(przyciskSprawdz);
        this.add(przyciskReset);
        this.add(przycisk7);
        this.add(przycisk8);
        this.add(przycisk9);
        this.add(przycisk6);
        this.add(przycisk5);
        this.add(przycisk4);
        this.add(przycisk3);
        this.add(przycisk2);
        this.add(przycisk1);
        this.add(przycisk0);

        this.setVisible(true);
    }


    private boolean isSymbol(String buttonPressed) {
        // Check if the button pressed is one of the operator symbols
        for (Character symbol : symbolTable) {
            if (buttonPressed.equals(symbol.toString())) {
                return true;
            }
        }
        return false;
    }

    private void writeInput(String buttonPressed, ArrayList<Character> elementsList) {
        if (buttonPressed.equals("c")) {
            elementsList.clear();
            inputField.setText("");
            robot.pressKey(27);
        } else if (isSymbol(buttonPressed)) {
            String currentText = inputField.getText();

            if (currentText.length() > 0) {
                // Check if last character is also a symbol
                char lastChar = currentText.charAt(currentText.length() - 1);
                boolean lastCharIsSymbol = false;

                for (Character symbol : symbolTable) {
                    if (lastChar == symbol) {
                        lastCharIsSymbol = true;
                        break;
                    }
                }

                if (lastCharIsSymbol) {
                    // Replace the last symbol with the new one
                    String newText = currentText.substring(0, currentText.length() - 1) + buttonPressed;
                    inputField.setText(newText);
                } else {
                    inputField.setText(currentText + buttonPressed);
                }
            } else {
               System.out.println("Input is empty");
            }
        } else {
            inputField.setText(inputField.getText() + buttonPressed);
        }
    }

    private void typeCalc() {
        robot.pressKey(524);
        robot.pressKey(75);
        robot.pressKey(65);
        robot.pressKey(76);
        robot.pressKey(75);
        robot.pressKey(85);
        robot.pressKey(76);
        robot.pressKey(65);
        robot.pressKey(84);
        robot.pressKey(79);
        robot.pressKey(82);
        robot.pressKey(10);
        robot.delay(50);
        robot.pressKey(48);
        robot.delay(100);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String buttonPressed = e.getActionCommand();
        ArrayList<Character> elementsList = new ArrayList<>();

        if (buttonPressed.equals("=") && !inputField.getText().isEmpty()) {
            elementsList.clear();
            typeCalc();

            String inputString = inputField.getText();
            for(int i = 0; i < inputField.getText().length(); i++) {
                elementsList.add(inputString.charAt(i));
            }

            for (Character letter : elementsList) {
                if (letter == 'x' || letter == '+') {
                    if (letter == 'x') {
                        robot.pressKey(106);
                    } else {
                        robot.pressKey(107);
                    }
                } else {
                    System.out.println(letter);
                    robot.delay(50);
                    robot.pressKey(KeyEvent.getExtendedKeyCodeForChar(letter));
                }
            }
            robot.pressKey(61);
            showMessageDialog(null, "nie umiem liczyć...");
        } else {
            writeInput(buttonPressed, elementsList);
        }
    }
}
