import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class TimerApp {

    private static int seconds = 0; // Zamanlayıcıyı saklamak için saniye değişkeni
    private static boolean running = false; // Zamanlayıcının durumu
    private static Timer timer; // Zamanlayıcı nesnesi
    private static JLabel timerLabel; // Zamanı gösterecek etiket

    public static void main(String[] args) {
        // Ana pencereyi oluştur
        JFrame frame = new JFrame("Timer Application");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(300, 150);

        // JPanel oluştur ve yerleşim yöneticisi ayarla
        JPanel panel = new JPanel();
        panel.setLayout(new BorderLayout());

        // Zamanlayıcı etiketi oluştur
        timerLabel = new JLabel("Time: 0", SwingConstants.CENTER);
        timerLabel.setFont(new Font("Serif", Font.PLAIN, 30));
        panel.add(timerLabel, BorderLayout.CENTER);

        // Başlat/Durdur düğmesini oluştur
        JButton startStopButton = new JButton("Start");
        startStopButton.setFont(new Font("Serif", Font.PLAIN, 20));
        panel.add(startStopButton, BorderLayout.SOUTH);

        // Zamanlayıcıyı başlatacak/duracak işlevi ekle
        startStopButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (running) {
                    // Zamanlayıcıyı durdur
                    running = false;
                    startStopButton.setText("Start");
                    timer.stop();
                } else {
                    // Zamanlayıcıyı başlat
                    running = true;
                    startStopButton.setText("Stop");
                    startTimer();
                }
            }
        });

        // Pencereyi göster
        frame.add(panel);
        frame.setVisible(true);
    }

    // Zamanlayıcıyı başlatma işlevi
    private static void startTimer() {
        // Timer nesnesi oluştur (1 saniyede bir tetiklenecek)
        timer = new Timer(1000, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                seconds++; // Saniye sayısını artır
                timerLabel.setText("Time: " + seconds); // Etiketi güncelle
            }
        });

        timer.start(); // Zamanlayıcıyı başlat
    }
}

