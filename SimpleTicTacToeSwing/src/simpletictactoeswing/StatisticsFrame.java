package simpletictactoeswing;

import javax.swing.*;
import java.awt.*;

public class StatisticsFrame extends JFrame {

    private Player currentPlayer;
    private PlayerService playerService;

    public StatisticsFrame(Player player) {
        this.playerService = new PlayerService();

        Player refreshed = playerService.getPlayerById(player.getId());
        this.currentPlayer = (refreshed != null) ? refreshed : player;

        initComponents();
    }

    private void initComponents() {
        setTitle("Statistik Saya");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(430, 500);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(new Color(25, 25, 55));

        JLabel lblTitle = new JLabel("📊 Statistik Saya", SwingConstants.CENTER);
        lblTitle.setFont(new Font("Segoe UI Emoji", Font.BOLD, 24));
        lblTitle.setForeground(new Color(255, 215, 0));
        lblTitle.setBorder(BorderFactory.createEmptyBorder(25, 0, 10, 0));

        mainPanel.add(lblTitle, BorderLayout.NORTH);

        JPanel centerPanel = new JPanel(new BorderLayout());
        centerPanel.setBackground(new Color(25, 25, 55));
        centerPanel.setBorder(BorderFactory.createEmptyBorder(10, 35, 10, 35));

        JLabel lblName = new JLabel("Pemain: " + currentPlayer.getUsername(), SwingConstants.CENTER);
        lblName.setFont(new Font("Arial", Font.ITALIC, 15));
        lblName.setForeground(new Color(180, 180, 255));
        lblName.setBorder(BorderFactory.createEmptyBorder(0, 0, 15, 0));

        centerPanel.add(lblName, BorderLayout.NORTH);

        JPanel statsPanel = new JPanel(new GridLayout(6, 1, 0, 12));
        statsPanel.setBackground(new Color(25, 25, 55));

        int totalGames = currentPlayer.getWins()
                + currentPlayer.getLosses()
                + currentPlayer.getDraws();

        statsPanel.add(createStatRow(
                "🏆  Total Score",
                String.valueOf(currentPlayer.getScore()),
                new Color(255, 215, 0)
        ));

        statsPanel.add(createStatRow(
                "✅  Menang",
                String.valueOf(currentPlayer.getWins()),
                new Color(100, 255, 100)
        ));

        statsPanel.add(createStatRow(
                "❌  Kalah",
                String.valueOf(currentPlayer.getLosses()),
                new Color(255, 100, 100)
        ));

        statsPanel.add(createStatRow(
                "🤝  Seri",
                String.valueOf(currentPlayer.getDraws()),
                new Color(255, 200, 50)
        ));

        statsPanel.add(createStatRow(
                "🎮  Total Game",
                String.valueOf(totalGames),
                new Color(150, 200, 255)
        ));

        double winRate = 0;

        if (totalGames > 0) {
            winRate = (double) currentPlayer.getWins() / totalGames * 100;
        }

        statsPanel.add(createStatRow(
                "📈  Win Rate",
                String.format("%.1f%%", winRate),
                new Color(150, 220, 150)
        ));

        centerPanel.add(statsPanel, BorderLayout.CENTER);

        mainPanel.add(centerPanel, BorderLayout.CENTER);

        JPanel footerPanel = new JPanel();
        footerPanel.setBackground(new Color(25, 25, 55));
        footerPanel.setBorder(BorderFactory.createEmptyBorder(10, 0, 20, 0));

        JButton btnClose = new JButton("Tutup");
        btnClose.setFont(new Font("Arial", Font.BOLD, 14));
        btnClose.setBackground(new Color(60, 60, 120));
        btnClose.setForeground(Color.WHITE);
        btnClose.setFocusPainted(false);
        btnClose.setBorderPainted(false);
        btnClose.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnClose.setPreferredSize(new Dimension(100, 38));

        btnClose.addActionListener(e -> {
            dispose();
        });

        footerPanel.add(btnClose);

        mainPanel.add(footerPanel, BorderLayout.SOUTH);

        add(mainPanel);
    }

    private JPanel createStatRow(String label, String value, Color valueColor) {
        JPanel row = new JPanel(new GridBagLayout());
        row.setBackground(new Color(40, 40, 80));
        row.setBorder(BorderFactory.createEmptyBorder(10, 18, 10, 18));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridy = 0;
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel lblLabel = new JLabel(label);
        lblLabel.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 15));
        lblLabel.setForeground(Color.WHITE);

        gbc.gridx = 0;
        gbc.weightx = 1.0;
        gbc.anchor = GridBagConstraints.WEST;
        row.add(lblLabel, gbc);

        JLabel lblValue = new JLabel(value);
        lblValue.setFont(new Font("Arial", Font.BOLD, 18));
        lblValue.setForeground(valueColor);
        lblValue.setHorizontalAlignment(SwingConstants.RIGHT);

        gbc.gridx = 1;
        gbc.weightx = 0;
        gbc.anchor = GridBagConstraints.EAST;
        row.add(lblValue, gbc);

        return row;
    }
}