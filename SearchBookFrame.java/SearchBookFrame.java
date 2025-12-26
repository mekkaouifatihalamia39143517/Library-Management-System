import javax.swing.*;
import java.awt.*;

public class SearchBookFrame extends JFrame {

    public SearchBookFrame() {
        setTitle("Search Book");
        setSize(450, 350);
        setLocationRelativeTo(null);

        JTextField search = new JTextField();
        JTextArea result = new JTextArea();
        result.setEditable(false);
        result.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        JButton btn = new JButton("Search");

        setLayout(new BorderLayout(10,10));
        add(search, BorderLayout.NORTH);
        add(new JScrollPane(result), BorderLayout.CENTER);
        add(btn, BorderLayout.SOUTH);

        btn.addActionListener(e -> {
            if (search.getText().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Enter book title");
            } else {
                Book b = Library.searchBook(search.getText());
                if (b == null) {
                    result.setText("Book not found");
                } else {
                    result.setText(
                        "Title: " + b.getTitle() +
                        "\nAuthor: " + b.getAuthor() +
                        "\nYear: " + b.getYear() +
                        "\nBorrowed: " + (b.isBorrowed() ? "Yes" : "No")
                    );
                }
            }
        });

        setVisible(true);
    }
}
