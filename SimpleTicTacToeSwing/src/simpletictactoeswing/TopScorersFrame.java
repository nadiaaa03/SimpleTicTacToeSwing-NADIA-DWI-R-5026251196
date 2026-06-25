package simpletictactoeswing;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.DefaultTableCellRenderer;
import java.awt.*;
import java.util.ArrayList;

public class TopScorersFrame extends JFrame {

    private JTable table;
    private PlayerService playerService;

    public TopScorersFrame() {
        playerService = new PlayerService();
        initComponents();
    }

    private void initComponents() {
        setTitle("Top 5 Pemain");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(500, 400);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(new Color(25, 25, 55));

        JLabel lblTitle = new JLabel("🏆 Top 5 Pemain Terbaik", SwingConstants.CENTER);
        lblTitle.setFont(new Font("Segoe UI Emoji", Font.BOLD, 20));
        lblTitle.setForeground(new Color(255, 215, 0));
        lblTitle.setBorder(BorderFactory.createEmptyBorder(20, 0, 15, 0));

        mainPanel.add(lblTitle, BorderLayout.NORTH);

        String[] columns = {"Rank", "Username", "Menang", "Kalah", "Seri", "Score"};

        DefaultTableModel model = new DefaultTableModel(columns, 0) {
            public boolean isCellEditable(int row, int col) {
                return false;
            }
        };

        ArrayList<Player> topPlayers = playerService.getTopFiveScorers();

        for (int i = 0; i < topPlayers.size(); i++) {
            Player p = topPlayers.get(i);

            String rank;

            if (i == 0) {
                rank = "🥇 1";
            } else if (i == 1) {
                rank = "🥈 2";
            } else if (i == 2) {
                rank = "🥉 3";
            } else {
                rank = String.valueOf(i + 1);
            }

            model.addRow(new Object[]{
                    rank,
                    p.getUsername(),
                    p.getWins(),
                    p.getLosses(),
                    p.getDraws(),
                    p.getScore()
            });
        }

        if (topPlayers.isEmpty()) {
            model.addRow(new Object[]{"", "Belum ada data", "", "", "", ""});
        }

        table = new JTable(model);
        table.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 13));
        table.setRowHeight(35);
        table.setBackground(new Color(35, 35, 70));
        table.setForeground(Color.WHITE);
        table.setGridColor(new Color(70, 70, 120));
        table.setSelectionBackground(new Color(80, 80, 150));
        table.setSelectionForeground(Color.WHITE);

        table.getTableHeader().setFont(new Font("Arial", Font.BOLD, 13));
        table.getTableHeader().setBackground(new Color(50, 50, 100));
        table.getTableHeader().setForeground(new Color(255, 215, 0));
        table.getTableHeader().setReorderingAllowed(false);

        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(SwingConstants.CENTER);
        centerRenderer.setBackground(new Color(35, 35, 70));
        centerRenderer.setForeground(Color.WHITE);

        for (int i = 0; i < table.getColumnCount(); i++) {
            table.getColumnModel().getColumn(i).setCellRenderer(centerRenderer);
        }

        table.getColumnModel().getColumn(0).setPreferredWidth(50);
        table.getColumnModel().getColumn(1).setPreferredWidth(130);
        table.getColumnModel().getColumn(2).setPreferredWidth(60);
        table.getColumnModel().getColumn(3).setPreferredWidth(60);
        table.getColumnModel().getColumn(4).setPreferredWidth(60);
        table.getColumnModel().getColumn(5).setPreferredWidth(70);

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createEmptyBorder(0, 20, 0, 20));
        scrollPane.getViewport().setBackground(new Color(35, 35, 70));

        mainPanel.add(scrollPane, BorderLayout.CENTER);

        JPanel footerPanel = new JPanel();
        footerPanel.setBackground(new Color(25, 25, 55));
        footerPanel.setBorder(BorderFactory.createEmptyBorder(10, 0, 15, 0));

        JButton btnClose = new JButton("Tutup");
        btnClose.setFont(new Font("Arial", Font.BOLD, 13));
        btnClose.setBackground(new Color(60, 60, 120));
        btnClose.setForeground(Color.WHITE);
        btnClose.setFocusPainted(false);
        btnClose.setBorderPainted(false);
        btnClose.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnClose.setPreferredSize(new Dimension(100, 35));

        btnClose.addActionListener(e -> {
            dispose();
        });

        footerPanel.add(btnClose);

        mainPanel.add(footerPanel, BorderLayout.SOUTH);

        add(mainPanel);
    }
}