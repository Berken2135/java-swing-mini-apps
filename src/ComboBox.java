import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class ComboBox {
    public static void main(String[] args) {
        // Pencere oluştur
        JFrame frame = new JFrame("Dropdown List Color Change");

        // Panel oluştur
        JPanel panel = new JPanel();
        panel.setPreferredSize(new Dimension(300, 200));

        // Renkler için bir dizi oluştur
        String[] colors = {"Red", "Green", "Blue"};

        // Dropdown list (JComboBox) oluştur
        JComboBox<String> colorComboBox = new JComboBox<>(colors);

        // Dropdown list'ye bir ActionListener ekle
        colorComboBox.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Seçilen rengi al
                String selectedColor = (String) colorComboBox.getSelectedItem();

                // Seçilen renge göre panelin arka planını değiştir
                switch (selectedColor) {
                    case "Red":
                        panel.setBackground(Color.RED);
                        break;
                    case "Green":
                        panel.setBackground(Color.GREEN);
                        break;
                    case "Blue":
                        panel.setBackground(Color.BLUE);
                        break;
                    default:
                        panel.setBackground(Color.WHITE);
                        break;
                }
            }
        });

        // Pencere düzenini ayarla ve bileşenleri ekle
        frame.setLayout(new FlowLayout());
        frame.add(new JLabel("Select a color:"));
        frame.add(colorComboBox);
        frame.add(panel);

        // Pencerenin boyutunu ve kapanma davranışını ayarla
        frame.setSize(400, 300);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Pencereyi görünür yap
        frame.setVisible(true);
    }
}