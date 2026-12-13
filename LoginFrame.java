package passwordsecurity;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.Connection;
import java.sql.PreparedStatement;

public class LoginFrame extends JFrame implements ActionListener {

    private static final long serialVersionUID = 1L;

    JLabel lblUser, lblPass, lblStrength, lblResult, lblTitle;
    JTextField txtUser;
    JPasswordField txtPass;
    JButton btnCheck;

    public LoginFrame() {

        setTitle("Password Security Testing");
        setSize(500, 350);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);

        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(new Color(245, 248, 250));

        Font titleFont = new Font("Segoe UI", Font.BOLD, 22);
        Font font = new Font("Segoe UI", Font.PLAIN, 15);

        lblTitle = new JLabel("Password Security Testing");
        lblTitle.setFont(titleFont);
        lblTitle.setBounds(70, 20, 350, 30);

        lblUser = new JLabel("Username");
        lblUser.setFont(font);
        lblUser.setBounds(40, 80, 100, 30);

        txtUser = new JTextField();
        txtUser.setBounds(170, 80, 250, 30);

        lblPass = new JLabel("Password");
        lblPass.setFont(font);
        lblPass.setBounds(40, 130, 100, 30);

        txtPass = new JPasswordField();
        txtPass.setBounds(170, 130, 250, 30);

        lblStrength = new JLabel("Strength");
        lblStrength.setFont(font);
        lblStrength.setBounds(40, 180, 100, 30);

        lblResult = new JLabel("-");
        lblResult.setFont(new Font("Segoe UI", Font.BOLD, 16));
        lblResult.setBounds(170, 180, 150, 30);

        btnCheck = new JButton("Check Password");
        btnCheck.setBounds(150, 240, 180, 40);
        btnCheck.addActionListener(this);

        panel.add(lblTitle);
        panel.add(lblUser);
        panel.add(txtUser);
        panel.add(lblPass);
        panel.add(txtPass);
        panel.add(lblStrength);
        panel.add(lblResult);
        panel.add(btnCheck);

        add(panel);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        String username = txtUser.getText();
        String password = new String(txtPass.getPassword());

        String strength = PasswordChecker.checkPassword(password);

        lblResult.setText(strength);

        try {

            Connection con = DBConnection.getConnection();

            String sql = "INSERT INTO users(username,password,strength) VALUES(?,?,?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, username);
            ps.setString(2, password);
            ps.setString(3, strength);

            ps.executeUpdate();

            JOptionPane.showMessageDialog(this,
                    "Password Tested and Saved Successfully!");

            con.close();

        } catch (Exception ex) {

            JOptionPane.showMessageDialog(this,
                    "Database Error\n" + ex.getMessage());

        }

    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(new Runnable() {

            @Override
            public void run() {

                new LoginFrame();

            }

        });

    }

}