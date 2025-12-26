import javax.swing.*;
import java.awt.*;

public class AddBookFrame extends JFrame {

    public AddBookFrame() {
        setTitle("Add Book");
        setSize(400, 300);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel panel = new JPanel(new GridLayout(4,2,10,10)) {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                GradientPaint gp = new GradientPaint(0,0,new Color(135,206,250),0,getHeight(),Color.WHITE);
                g2d.setPaint(gp);
                g2d.fillRect(0,0,getWidth(),getHeight());
            }
        };
        panel.setBorder(BorderFactory.createEmptyBorder(20,20,20,20));

        JTextField title = new JTextField();
        JTextField author = new JTextField();
        JTextField year = new JTextField();
        JButton addBtn = new JButton("Add");

        addBtn.setFont(new Font("Segoe UI", Font.BOLD, 16));
        addBtn.setBackground(new Color(0,120,215));
        addBtn.setForeground(Color.WHITE);
        addBtn.setFocusPainted(false);

        // Hover effect
        addBtn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                addBtn.setBackground(new Color(30,100,200));
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                addBtn.setBackground(new Color(0,120,215));
            }
        });

        panel.add(new JLabel("Title:"));
        panel.add(title);
        panel.add(new JLabel("Author:"));
        panel.add(author);
        panel.add(new JLabel("Year:"));
        panel.add(year);
        panel.add(new JLabel(""));
        panel.add(addBtn);

        add(panel);

        addBtn.addActionListener(e -> {
            if (title.getText().isEmpty() || author.getText().isEmpty() || year.getText().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Fill all fields");
            } else {
                try {
                    int y = Integer.parseInt(year.getText());
                    Library.addBook(new Book(title.getText(), author.getText(), y));
                    JOptionPane.showMessageDialog(this, "Book added successfully");
                    dispose();
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(this, "Year must be a number");
                }
            }
        });

        setVisible(true);
    }
}
