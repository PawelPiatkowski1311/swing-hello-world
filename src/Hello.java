import javax.swing.*;

public class Hello extends JFrame {
    Hello(){
        System.out.println("Konstruktor");
        setSize(400,400);
        setTitle("Hello");

        JButton button = new JButton("Hello");
        add(button);
        button.addActionListener(new ButtonListener());

        setVisible(true);
    }
}
