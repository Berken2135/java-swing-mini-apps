import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class BackgroundColorChange {
    public static void main(String[] args) {
        // Pencere oluştur
        JFrame frame = new JFrame("Background Color Change");

        // Panel oluştur
        JPanel panel = new JPanel();
        panel.setPreferredSize(new Dimension(300, 200));

        // Kırmızı butonu oluştur
        JButton redButton = new JButton("Red");
        redButton.addActionListener(e -> panel.setBackground(Color.RED));

        // Yeşil butonu oluştur
        JButton greenButton = new JButton("Green");
        greenButton.addActionListener(e -> panel.setBackground(Color.GREEN));

        // Mavi butonu oluştur
        JButton blueButton = new JButton("Blue");
        blueButton.addActionListener(e -> panel.setBackground(Color.BLUE));

        // Pencere düzenini ayarla ve bileşenleri ekle
        frame.setLayout(new FlowLayout());
        frame.add(redButton);
        frame.add(greenButton);
        frame.add(blueButton);
        frame.add(panel);

        // Pencerenin boyutunu ve kapanma davranışını ayarla
        frame.setSize(400, 300);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Pencereyi görünür yap
        frame.setVisible(true);

        /*
        * JPanel: Panel, arka plan renginin değiştirileceği alandır.
        JButton: Her biri farklı bir renk seçeneği sunan üç buton oluşturulmuştur.
        ActionListener: Her butona bir dinleyici eklenmiştir. Tıklama durumunda panelin arka plan rengi değiştirilir.
        Color.RED, Color.GREEN, Color.BLUE: Java'nın Color sınıfından gelen sabit renk değerleri kullanılmıştır.
        FlowLayout: Pencere düzeni bileşenleri düzgün bir şekilde yerleştirir.
        *
        *
        * */
    }
}