import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ButtonExample {
    public static void main(String[] args) {
        // Çerçeve oluştur.
        JFrame frame = new JFrame("Button Example");
        frame.setSize(400, 300);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(null); // Use null layout for absolute positioning

        // Butonu oluştur
        JButton button = new JButton("Click Me");
        button.setBounds(150, 100, 100, 40); // Set position and size of the button

        // Butona aksiyon ekle
        button.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Print "Button Clicked" to the console
                System.out.println("Button Clicked");
            }
        });

        // Buton ekle
        frame.add(button);

        // Butonu görünür yap
        frame.setVisible(true);
    }
}