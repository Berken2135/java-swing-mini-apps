import javax.swing.*;

public class SimpleWindow {
    public static void main(String[] args) {
        // Pencere oluştur
        JFrame frame = new JFrame("Welcome to GUI!");

        // Pencerenin boyutunu ayarla
        frame.setSize(400, 300);

        // Pencerenin kapatma davranışını ayarla
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Pencereyi görünür yap
        frame.setVisible(true);
    }
}
