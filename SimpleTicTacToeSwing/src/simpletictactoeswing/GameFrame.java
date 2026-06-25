package simpletictactoeswing;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class GameFrame extends JFrame {
    private Player currentPlayer;
    private PlayerService playerService;
    private GameLogic gameLogic;
    private JButton[] buttons;
    private JLabel lblStatus;
    private JLabel lblScore;
    private boolean gameOver;

    public GameFrame(Player player) {
        this.currentPlayer = player;
        this.playerService = new PlayerService();
        this.gameLogic = new GameLogic();
        this.gameOver = false;
        initComponents();
    }

    private void initComponents() {
        setTitle("Tic-Tac-Toe - Game");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(450, 550);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(new Color(20, 20, 50));

        // Header
        JPanel headerPanel = new JPanel(new GridLayout(2, 1));
        headerPanel.setBackground(new Color(20, 20, 50));
        headerPanel.setBorder(BorderFactory.createEmptyBorder(15, 10, 5, 10));

        JLabel lblTitle = new JLabel("Tic-Tac-Toe", SwingConstants.CENTER);
        lblTitle.setFont(new Font("Arial", Font.BOLD, 22));
        lblTitle.setForeground(new Color(255, 215, 0));
        headerPanel.add(lblTitle);

        lblStatus = new JLabel("Giliran kamu! (X)", SwingConstants.CENTER);
        lblStatus.setFont(new Font("Arial", Font.ITALIC, 14));
        lblStatus.setForeground(new Color(150, 220, 150));
        headerPanel.add(lblStatus);

        mainPanel.add(headerPanel, BorderLayout.NORTH);

        // Board 3x3
        JPanel boardPanel = new JPanel(new GridLayout(3, 3, 5, 5));
        boardPanel.setBackground(new Color(20, 20, 50));
        boardPanel.setBorder(BorderFactory.createEmptyBorder(10, 30, 10, 30));

        buttons = new JButton[9];
        for (int i = 0; i < 9; i++) {
            buttons[i] = new JButton(" ");
            buttons[i].setFont(new Font("Arial", Font.BOLD, 36));
            buttons[i].setBackground(new Color(50, 50, 100));
            buttons[i].setForeground(Color.WHITE);
            buttons[i].setFocusPainted(false);
            buttons[i].setBorderPainted(false);
            buttons[i].setCursor(new Cursor(Cursor.HAND_CURSOR));
            buttons[i].setPreferredSize(new Dimension(110, 110));
            boardPanel.add(buttons[i]);

            final int index = i;
            buttons[i].addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    handlePlayerMove(index);
                }
            });
        }

        mainPanel.add(boardPanel, BorderLayout.CENTER);

        // Footer panel
        JPanel footerPanel = new JPanel(new GridLayout(2, 1));
        footerPanel.setBackground(new Color(20, 20, 50));
        footerPanel.setBorder(BorderFactory.createEmptyBorder(5, 0, 15, 0));

        lblScore = new JLabel("Score: " + currentPlayer.getScore(), SwingConstants.CENTER);
        lblScore.setFont(new Font("Arial", Font.PLAIN, 13));
        lblScore.setForeground(new Color(200, 200, 200));
        footerPanel.add(lblScore);

        JButton btnBack = new JButton("← Kembali ke Menu");
        btnBack.setFont(new Font("Arial", Font.PLAIN, 12));
        btnBack.setBackground(new Color(80, 80, 80));
        btnBack.setForeground(Color.WHITE);
        btnBack.setFocusPainted(false);
        btnBack.setBorderPainted(false);
        btnBack.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnBack.addActionListener(e -> {
            if (!gameOver) {
                int confirm = JOptionPane.showConfirmDialog(this,
                    "Game belum selesai. Yakin kembali ke menu?",
                    "Konfirmasi", JOptionPane.YES_NO_OPTION);
                if (confirm != JOptionPane.YES_OPTION) return;
            }
            // Refresh data player dari database sebelum kembali
            Player refreshed = playerService.getPlayerById(currentPlayer.getId());
            Player toPass = (refreshed != null) ? refreshed : currentPlayer;
            MainMenuFrame menuFrame = new MainMenuFrame(toPass);
            menuFrame.setVisible(true);
            this.dispose();
        });

        JPanel btnPanel = new JPanel();
        btnPanel.setBackground(new Color(20, 20, 50));
        btnPanel.add(btnBack);
        footerPanel.add(btnPanel);

        mainPanel.add(footerPanel, BorderLayout.SOUTH);
        add(mainPanel);
    }

    private void handlePlayerMove(int index) {
        if (gameOver) return;

        // Lakukan move pemain
        boolean moved = gameLogic.makeMove(index, 'X');
        if (!moved) {
            JOptionPane.showMessageDialog(this, "Cell sudah terisi! Pilih cell lain.", "Move Tidak Valid", JOptionPane.WARNING_MESSAGE);
            return;
        }

        // Update tampilan tombol
        buttons[index].setText("X");
        buttons[index].setForeground(new Color(100, 200, 255));
        buttons[index].setBackground(new Color(30, 60, 120));

        // Cek apakah pemain menang
        if (gameLogic.checkWinner('X')) {
            finishGame("WIN");
            return;
        }

        // Cek seri
        if (gameLogic.isDraw()) {
            finishGame("DRAW");
            return;
        }

        // Giliran komputer
        lblStatus.setText("Komputer sedang berpikir...");
        lblStatus.setForeground(new Color(255, 200, 100));

        // Gunakan Timer agar ada jeda sebentar
        Timer timer = new Timer(400, new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                int compIndex = gameLogic.computerMove();
                if (compIndex >= 0) {
                    gameLogic.makeMove(compIndex, 'O');
                    buttons[compIndex].setText("O");
                    buttons[compIndex].setForeground(new Color(255, 100, 100));
                    buttons[compIndex].setBackground(new Color(120, 30, 30));

                    // Cek komputer menang
                    if (gameLogic.checkWinner('O')) {
                        finishGame("LOSE");
                        return;
                    }

                    // Cek seri setelah move komputer
                    if (gameLogic.isDraw()) {
                        finishGame("DRAW");
                        return;
                    }
                }
                lblStatus.setText("Giliran kamu! (X)");
                lblStatus.setForeground(new Color(150, 220, 150));
            }
        });
        timer.setRepeats(false);
        timer.start();
    }

    private void finishGame(String result) {
        gameOver = true;

        // Update database
        playerService.updateStatistics(currentPlayer, result);

        // Ambil data terbaru untuk tampilkan score
        Player refreshed = playerService.getPlayerById(currentPlayer.getId());
        if (refreshed != null) {
            currentPlayer = refreshed;
        }

        // Nonaktifkan semua tombol
        for (JButton btn : buttons) {
            btn.setEnabled(false);
        }

        String message;
        String statusText;
        Color statusColor;

        if (result.equals("WIN")) {
            message = "🎉 Selamat! Kamu MENANG! (+10 poin)";
            statusText = "MENANG! 🎉";
            statusColor = new Color(100, 255, 100);
        } else if (result.equals("LOSE")) {
            message = "😢 Kamu KALAH! Coba lagi!";
            statusText = "KALAH 😢";
            statusColor = new Color(255, 100, 100);
        } else {
            message = "🤝 SERI! Game berakhir imbang! (+3 poin)";
            statusText = "SERI 🤝";
            statusColor = new Color(255, 200, 50);
        }

        lblStatus.setText(statusText);
        lblStatus.setForeground(statusColor);
        lblScore.setText("Score sekarang: " + currentPlayer.getScore());

        int choice = JOptionPane.showOptionDialog(this,
            message + "\n\nMau main lagi?",
            "Game Selesai",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.INFORMATION_MESSAGE,
            null,
            new String[]{"Main Lagi", "Kembali ke Menu"},
            "Main Lagi");

        if (choice == 0) {
            // Reset game
            gameLogic.resetBoard();
            gameOver = false;
            for (JButton btn : buttons) {
                btn.setText(" ");
                btn.setEnabled(true);
                btn.setBackground(new Color(50, 50, 100));
                btn.setForeground(Color.WHITE);
            }
            lblStatus.setText("Giliran kamu! (X)");
            lblStatus.setForeground(new Color(150, 220, 150));
        } else {
            MainMenuFrame menuFrame = new MainMenuFrame(currentPlayer);
            menuFrame.setVisible(true);
            this.dispose();
        }
    }
}