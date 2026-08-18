import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;

public class Main extends JFrame implements ActionListener
{
    JPanel panel;

    JLabel title, l1, l2, l3, l4, l5, l6;
    JTextField t1, t2, t3;

    JComboBox<String> category;

    JButton b1, b2;

    JTable table;
    DefaultTableModel model;

    double total = 0;

    Main()
    {
        // Main Panel
        panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(new Color(235, 242, 250));

        // Title
        title = new JLabel("PERSONAL FINANCE MANAGER");
        title.setFont(new Font("Arial", Font.BOLD, 24));
        title.setForeground(new Color(30, 60, 100));
        title.setBounds(230, 25, 400, 40);

        // Labels
        l1 = new JLabel("Monthly Income:");
        l2 = new JLabel("Expense Name:");
        l3 = new JLabel("Amount:");
        l4 = new JLabel("Category:");

        l1.setFont(new Font("Arial", Font.BOLD, 16));
        l2.setFont(new Font("Arial", Font.BOLD, 16));
        l3.setFont(new Font("Arial", Font.BOLD, 16));
        l4.setFont(new Font("Arial", Font.BOLD, 16));

        l1.setBounds(70, 100, 150, 35);
        l2.setBounds(70, 150, 150, 35);
        l3.setBounds(70, 200, 150, 35);
        l4.setBounds(70, 250, 150, 35);

        // Text Fields
        t1 = new JTextField();
        t2 = new JTextField();
        t3 = new JTextField();

        t1.setBounds(230, 95, 350, 40);
        t2.setBounds(230, 145, 350, 40);
        t3.setBounds(230, 195, 350, 40);

        // Category
        category = new JComboBox<String>();

        category.addItem("Food");
        category.addItem("Travel");
        category.addItem("Shopping");
        category.addItem("Bills");
        category.addItem("Entertainment");
        category.addItem("Other");

        category.setBounds(230, 245, 350, 40);

        // Buttons
        b1 = new JButton("ADD EXPENSE");
        b2 = new JButton("DELETE SELECTED");

        b1.setBounds(250, 310, 170, 45);
        b2.setBounds(440, 310, 170, 45);

        b1.setBackground(new Color(50, 150, 90));
        b1.setForeground(Color.WHITE);

        b2.setBackground(new Color(190, 70, 70));
        b2.setForeground(Color.WHITE);

        b1.setFont(new Font("Arial", Font.BOLD, 14));
        b2.setFont(new Font("Arial", Font.BOLD, 14));

        b1.addActionListener(this);
        b2.addActionListener(this);

        // Total and Balance
        l5 = new JLabel("Total Expense: Rs. 0");
        l6 = new JLabel("Remaining Balance: Rs. 0");

        l5.setFont(new Font("Arial", Font.BOLD, 16));
        l6.setFont(new Font("Arial", Font.BOLD, 16));

        l5.setForeground(new Color(180, 70, 50));
        l6.setForeground(new Color(40, 100, 160));

        l5.setBounds(70, 380, 300, 35);
        l6.setBounds(380, 380, 350, 35);

        // Table
        model = new DefaultTableModel();

        model.addColumn("Expense Name");
        model.addColumn("Amount");
        model.addColumn("Category");

        table = new JTable(model);

        table.setRowHeight(35);
        table.setFont(new Font("Arial", Font.PLAIN, 14));

        table.getTableHeader().setFont(
                new Font("Arial", Font.BOLD, 14)
        );

        JScrollPane scrollPane = new JScrollPane(table);

        scrollPane.setBounds(70, 430, 660, 200);

        // Add Components
        panel.add(title);

        panel.add(l1);
        panel.add(t1);

        panel.add(l2);
        panel.add(t2);

        panel.add(l3);
        panel.add(t3);

        panel.add(l4);
        panel.add(category);

        panel.add(b1);
        panel.add(b2);

        panel.add(l5);
        panel.add(l6);

        panel.add(scrollPane);

        // JFrame
        setTitle("Personal Finance Manager");
        setSize(850, 720);
        setLayout(null);

        panel.setBounds(30, 20, 790, 660);

        add(panel);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e)
    {
        // ADD EXPENSE
        if(e.getSource() == b1)
        {
            double income =
                    Double.parseDouble(t1.getText());

            String name =
                    t2.getText();

            double amount =
                    Double.parseDouble(t3.getText());

            String cat =
                    category.getSelectedItem().toString();

            total = total + amount;

            double balance =
                    income - total;

            model.addRow(
                    new Object[]
                            {
                                    name,
                                    amount,
                                    cat
                            }
            );

            l5.setText(
                    "Total Expense: Rs. " + total
            );

            l6.setText(
                    "Remaining Balance: Rs. " + balance
            );

            t2.setText("");
            t3.setText("");
        }

        // DELETE SELECTED EXPENSE
        if(e.getSource() == b2)
        {
            int row = table.getSelectedRow();

            if(row != -1)
            {
                double amount =
                        Double.parseDouble(
                                table.getValueAt(row, 1).toString()
                        );

                total = total - amount;

                model.removeRow(row);

                double income =
                        Double.parseDouble(t1.getText());

                l5.setText(
                        "Total Expense: Rs. " + total
                );

                l6.setText(
                        "Remaining Balance: Rs. "
                                + (income - total)
                );
            }
        }
    }

    public static void main(String args[])
    {
        new Main();
    }
}