import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class MainFrame extends JFrame {

    public MainFrame() {
        setTitle("Library Management System");
        setSize(500, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setResizable(false);

        // Panel with Gradient Background
        JPanel mainPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                GradientPaint gp = new GradientPaint(0, 0, new Color(50, 150, 250),
                        0, getHeight(), new Color(100, 200, 250));
                g2d.setPaint(gp);
                g2d.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        mainPanel.setLayout(new BorderLayout(30,30));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(40,40,40,40));

        JLabel title = new JLabel("Library System", JLabel.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 28));
        title.setForeground(Color.WHITE);

        JPanel buttons = new JPanel(new GridLayout(4,1,20,20));
        buttons.setOpaque(false); 

        String[] btnNames = {"Add Book", "Search Book", "Borrow Book", "Exit"};
        JButton[] btns = new JButton[4];

        for (int i = 0; i < btns.length; i++) {
            JButton b = new JButton(btnNames[i]);
            b.setFont(new Font("Segoe UI", Font.BOLD, 18));
            b.setBackground(new Color(0, 120, 215));
            b.setForeground(Color.WHITE);
            b.setFocusPainted(false);
            b.setBorder(BorderFactory.createEmptyBorder(10,10,10,10));

            // Hover effect
            b.addMouseListener(new MouseAdapter() {
                @Override
                public void mouseEntered(MouseEvent e) {
                    b.setBackground(new Color(30, 100, 200));
                }
                @Override
                public void mouseExited(MouseEvent e) {
                    b.setBackground(new Color(0, 120, 215));
                }
            });

            btns[i] = b;
            buttons.add(b);
        }

        mainPanel.add(title, BorderLayout.NORTH);
        mainPanel.add(buttons, BorderLayout.CENTER);
        add(mainPanel);

        btns[0].addActionListener(e -> new AddBookFrame());
        btns[1].addActionListener(e -> new SearchBookFrame());
        btns[2].addActionListener(e -> new BorrowBookFrame());
        btns[3].addActionListener(e -> System.exit(0));

        setVisible(true);
    }
}


