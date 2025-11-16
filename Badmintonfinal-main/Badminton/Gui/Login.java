package Gui;
import java.awt.*;
import java.io.File;
import javax.swing.*;

public class Login extends JFrame {
    private Font FontITCKRIST;
    private Font FontTWCENMT;
    
    JTextField textFieldEmail = new JTextField();
    JTextField textFieldPassword = new JTextField();

    public Login() {
        //setUpFont();
        setUpLookAndFeel();

        setResizable(false);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(new Dimension(550, 700));
        setLocationRelativeTo(null);
        setVisible(true);
        initComponents();
    }

    public  void initComponents() {

        JPanel panelMain = new JPanel();
        panelMain.setLayout(new BoxLayout(panelMain, BoxLayout.Y_AXIS));
        panelMain.setPreferredSize(new Dimension(440, 664));
        panelMain.setSize(new Dimension(440, 664));
        panelMain.setBackground(new Color(152, 154, 252));
        add(panelMain);

        JPanel panelTop = new JPanel(new FlowLayout(FlowLayout.CENTER,0,30));
        panelTop.setMaximumSize(new Dimension(350,100));
        panelTop.setBackground(Color.BLUE);
        panelTop.setOpaque(false);

        JLabel labelBadmintonBooking = new JLabel("Badminton Booking");
        //labelBadmintonBooking.setFont(FontTWCENMT.deriveFont(1).deriveFont((float)40));
        labelBadmintonBooking.setForeground(new Color(233, 235, 142));
        labelBadmintonBooking.setFont(new java.awt.Font("Microsoft YaHei UI", 1, 30)); // NOI18N

        panelTop.add(labelBadmintonBooking);

        JPanel panelButtom = new JPanel(null);
        panelButtom.setMaximumSize(new Dimension(450,500));
        panelButtom.setBackground(Color.WHITE);

        JLabel labelLogin = new JLabel("Login");
        //labelLogin.setFont(FontTWCENMT.deriveFont(1).deriveFont((float)32));
        labelLogin.setBounds(190, 5, 100, 40);
        labelLogin.setFont(new java.awt.Font("Microsoft YaHei UI", 1, 25));
        
        JPanel panelIn = new JPanel(null);
        panelIn.setBackground(new Color(213, 217, 223));
        panelIn.setBounds(50, 60, 350, 200);
        
        JLabel labelEmail = new JLabel("Email  ");
        //labelEmail.setFont(FontTWCENMT.deriveFont(1).deriveFont((float)18));
        labelEmail.setBounds(30, 15, 100, 40);
        labelEmail.setFont(new java.awt.Font("Microsoft YaHei UI", 1, 15));
        
        textFieldEmail = new JTextField();
        textFieldEmail.setBounds(30, 55, 280, 30);
        
        
        JLabel labelPassword = new JLabel("Password  ");
        //labelPassword.setFont(FontTWCENMT.deriveFont(1).deriveFont((float)18));
        labelPassword.setBounds(30, 100, 100, 40);
        labelPassword.setFont(new java.awt.Font("Microsoft YaHei UI", 1, 15));
        
        textFieldPassword = new JPasswordField();
        textFieldPassword.setBounds(30, 140, 280, 30);

        textFieldEmail.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jTextFieldEmailActionPerformed(evt);
            }

        });

        textFieldPassword.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jTextFieldPasswordActionPerformed(evt);
            }

            
        });

        panelIn.add(textFieldPassword);
        panelIn.add(textFieldEmail);
        panelIn.add(labelPassword);
        panelIn.add(labelEmail);
        
        JButton buttonOk = new JButton("OK");
        buttonOk.setBackground(new Color(41, 126, 255));
        //buttonOk.setFont(FontTWCENMT.deriveFont(1).deriveFont((float)18));
        buttonOk.setForeground(Color.WHITE);
        buttonOk.setBounds(48, 280, 250, 40);

        JButton buttonRegister = new JButton("Register");
        buttonRegister.setBackground(new Color(41, 126, 255));
        buttonRegister.setForeground(Color.WHITE);
        //buttonRegister.setFont(FontTWCENMT.deriveFont(1).deriveFont((float)14));
        buttonRegister.setBounds(300, 280, 100, 40);

        buttonOk.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButtonOkActionPerformed(evt);
         }
        });

        buttonRegister.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButtonRegisterActionPerformed(evt);
            }
        });

        //JFrame = new JFrame(photo)
        //frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
        
panelMain.setLayout(new BoxLayout(panelMain, BoxLayout.Y_AXIS));

        panelButtom.add(buttonRegister);
        panelButtom.add(buttonOk);
        panelButtom.add(panelIn);
        panelButtom.add(labelLogin);
        
        panelMain.add(panelTop);
        panelMain.add(panelButtom);
        panelMain.add(Box.createVerticalStrut(10));

        revalidate();
        repaint();

    }

    private void setUpFont() {
        File fileTwCenMT = new File("./Font/TwCenMT.ttf");
        File fileITCKRIST = new File("./Font/ITCKRIST.ttf");
        try {
            FontITCKRIST = Font.createFont(Font.TRUETYPE_FONT, fileITCKRIST).deriveFont((int) 1);
            FontTWCENMT = Font.createFont(Font.TRUETYPE_FONT, fileTwCenMT).deriveFont((int) 0);
        } catch (Exception e) {
            System.out.println(e);
        }
    }

    private void setUpLookAndFeel() {
        try {
            for (UIManager.LookAndFeelInfo info : UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (Exception ex) {
            java.util.logging.Logger.getLogger(Login.class.getName()).log(java.util.logging.Level.SEVERE,
                    null, ex);
        }
    }

    private void jTextFieldEmailActionPerformed(java.awt.event.ActionEvent evt) {

    }

    private void jTextFieldPasswordActionPerformed(java.awt.event.ActionEvent evt) {

    }

    private void jButtonOkActionPerformed(java.awt.event.ActionEvent evt) {                                         
        String EMAIL = textFieldEmail.getText();
        String PASSWORD = textFieldPassword.getText();
     // ตรวจสอบ Email + PASSWORD 
    if (EMAIL.isEmpty() || PASSWORD.isEmpty()) {
        JOptionPane.showMessageDialog(this, "Please enter your Email or your Password");
        return;
    // if (Character.isLowerCase(PASSWORD.charAt(0))) {
    //     JOptionPane.showMessageDialog(this, "Please enter ");
    //         return;
    // }
    }
        boolean found = false;
    try (java.util.Scanner sc = new java.util.Scanner(new java.io.File("user.txt"))) {
        while (sc.hasNextLine()) {
        String line = sc.nextLine();
        String[] parts = line.split(",");
        if (parts.length == 2) {
            String savedName = parts[0].trim();
            String savedPhone = parts[1].trim();
            if (savedName.equals(EMAIL) && savedPhone.equals(PASSWORD)) {
                found = true;
                break;
            }
        }
    }
        } catch (java.io.FileNotFoundException e) {
            JOptionPane.showMessageDialog(this, "User file not found.");
             return;
    }

        if (!found) {
        JOptionPane.showMessageDialog(this, "User not registered. Please register first.");
        return;
    }
        UserPic userPic = new UserPic();
        userPic.setVisible(true);
        dispose();
    }
    private void jButtonRegisterActionPerformed(java.awt.event.ActionEvent evt) {                                         
        // TODO add your handling code here:
        Register register = new Register();
        register.setVisible(true);
        dispose();
    }
    public static void main(String[] args) {
        new Login();
    }
}
