package simpletictactoeswing;

import javax.swing.*;
import java.awt.*;

public class MainMenuFrame extends JFrame {

    private Player currentPlayer;
    private PlayerService playerService;

    private JButton btnStartGame;
    private JButton btnStatistics;
    private JButton btnTopScorers;
    private JButton btnExit;

    public MainMenuFrame(Player player) {
        this.currentPlayer = player;
        this.playerService = new PlayerService();

        Player latestPlayer = playerService.getPlayerById(currentPlayer.getId());

        if (latestPlayer != null) {
            this.currentPlayer = latestPlayer;
        }

        initComponents();
    }

    private void initComponents() {
        setTitle("Tic-Tac-Toe - Main Menu");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(400, 450);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(new Color(30, 30, 60));

        JPanel headerPanel = new JPanel(new GridLayout(2, 1));
        headerPanel.setBackground(new Color(30, 30, 60));
        headerPanel.setBorder(BorderFactory.createEmptyBorder(25, 0, 10, 0));

        JLabel lblTitle = new JLabel("TIC-TAC-TOE", SwingConstants.CENTER);
        lblTitle.setFont(new Font("Arial", Font.BOLD, 30));
        lblTitle.setForeground(new Color(255, 215, 0));
        headerPanel.add(lblTitle);

        JLabel lblWelcome = new JLabel("Halo, " + currentPlayer.getUsername() + "!", SwingConstants.CENTER);
        lblWelcome.setFont(new Font("Arial", Font.ITALIC, 14));
        lblWelcome.setForeground(new Color(200, 200, 255));
        headerPanel.add(lblWelcome);

        mainPanel.add(headerPanel, BorderLayout.NORTH);

        JPanel menuPanel = new JPanel(new GridLayout(4, 1, 0, 15));
        menuPanel.setBackground(new Color(30, 30, 60));
        menuPanel.setBorder(BorderFactory.createEmptyBorder(20, 60, 20, 60));

        btnStartGame = createMenuButton("🎮  Mulai Game", new Color(60, 60, 120));
        btnStatistics = createMenuButton("📊  Statistik Saya", new Color(60, 60, 120));
        btnTopScorers = createMenuButton("🏆  Top 5 Pemain", new Color(60, 60, 120));
        btnExit = createMenuButton("❌  Keluar", new Color(180, 50, 50));

        menuPanel.add(btnStartGame);
        menuPanel.add(btnStatistics);
        menuPanel.add(btnTopScorers);
        menuPanel.add(btnExit);

        mainPanel.add(menuPanel, BorderLayout.CENTER);

        JLabel lblScore = new JLabel("Score kamu: " + currentPlayer.getScore() + " poin", SwingConstants.CENTER);
        lblScore.setFont(new Font("Arial", Font.PLAIN, 12));
        lblScore.setForeground(new Color(150, 200, 150));
        lblScore.setBorder(BorderFactory.createEmptyBorder(0, 0, 15, 0));
        mainPanel.add(lblScore, BorderLayout.SOUTH);

        add(mainPanel);

        btnStartGame.addActionListener(e -> {
            GameFrame gameFrame = new GameFrame(currentPlayer);
            gameFrame.setVisible(true);
            this.dispose();
        });

        btnStatistics.addActionListener(e -> {
            StatisticsFrame statisticsFrame = new StatisticsFrame(currentPlayer);
            statisticsFrame.addWindowListener(new java.awt.event.WindowAdapter() {
                public void windowClosed(java.awt.event.WindowEvent e) {
                    MainMenuFrame.this.setVisible(true);
                }
            });
            statisticsFrame.setVisible(true);
            MainMenuFrame.this.setVisible(false);
        });
        
        btnTopScorers.addActionListener(e -> {
            TopScorersFrame topFrame = new TopScorersFrame();
            topFrame.addWindowListener(new java.awt.event.WindowAdapter() {
                public void windowClosed(java.awt.event.WindowEvent e) {
                    MainMenuFrame.this.setVisible(true);
                }
            });
            topFrame.setVisible(true);
            MainMenuFrame.this.setVisible(false);
        });

        btnExit.addActionListener(e -> {
            int confirm = JOptionPane.showConfirmDialog(
                    this,
                    "Yakin ingin keluar?",
                    "Konfirmasi Keluar",
                    JOptionPane.YES_NO_OPTION
            );

            if (confirm == JOptionPane.YES_OPTION) {
                System.exit(0);
            }
        });
    }

    private JButton createMenuButton(String text, Color normalColor) {
        JButton btn = new JButton(text);

        btn.setFont(new Font("Segoe UI Emoji", Font.BOLD, 15));
        btn.setBackground(normalColor);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setPreferredSize(new Dimension(0, 50));

        btn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent e) {
                btn.setBackground(normalColor.brighter());
            }

            public void mouseExited(java.awt.event.MouseEvent e) {
                btn.setBackground(normalColor);
            }
        });

        return btn;
    }
}