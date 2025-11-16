package Gui;
import java.awt.*;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import javax.swing.*;

public class Register extends JFrame {
    private Font FontITCKRIST;
    private Font FontTWCENMT;

    JTextField textFieldEmail = new JTextField();
    JPasswordField textFieldPassword = new JPasswordField();
    JPasswordField textFieldPasswordConfirm = new JPasswordField();

    public Register() {
        //setUpFont();
        setUpLookAndFeel();

        setResizable(false);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(new Dimension(550, 700));
        setLocationRelativeTo(null);
        setVisible(true);
        initComponents();
    }

    private void initComponents() {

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

        JLabel labelRegister = new JLabel("Register");
        //labelLogin.setFont(FontTWCENMT.deriveFont(1).deriveFont((float)32));
        //labelLogin.setForeground(new Color(233, 235, 142));
        labelRegister.setBounds(180, 5, 200, 40);
        labelRegister.setFont(new java.awt.Font("Microsoft YaHei UI", 1, 25));

        JButton buttonReturn = new JButton("Return");
        buttonReturn.setBackground(new Color(41, 126, 255));
        buttonReturn.setForeground(Color.WHITE);
        //buttonRegister.setFont(FontTWCENMT.deriveFont(1).deriveFont((float)14));
        buttonReturn.setBounds(48, 450, 100, 40);

        buttonReturn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ButtonReturnActionPerformed(evt);
            }
        });
        
        JPanel panelIn = new JPanel(null);
        panelIn.setBackground(new Color(213, 217, 223));
        panelIn.setBounds(50, 60, 350, 280);
        
        JLabel labelEmail = new JLabel("Email  ");
        //labelEmail.setFont(FontTWCENMT.deriveFont(1).deriveFont((float)18));
        labelEmail.setBounds(30, 15, 100, 40);
        labelEmail.setFont(new java.awt.Font("Microsoft YaHei UI", 1, 15));
        
        textFieldEmail = new JTextField();
        textFieldEmail.setBounds(30, 55, 280, 30);
        
        JLabel labelPassword = new JLabel("Password  ");
        //labelPassword.setFont(FontTWCENMT.deriveFont(1).deriveFont((float)18));
        labelPassword.setBounds(30, 95, 100, 40);
        labelPassword.setFont(new java.awt.Font("Microsoft YaHei UI", 1, 15));

        textFieldPassword = new JPasswordField();
        textFieldPassword.setBounds(30, 135, 280, 30);
        

        JLabel labelPasswordConfirm = new JLabel("Password Confirm  ");
        //labelPassword.setFont(FontTWCENMT.deriveFont(1).deriveFont((float)18));
        labelPasswordConfirm.setBounds(30, 175, 250, 40);
        labelPasswordConfirm.setFont(new java.awt.Font("Microsoft YaHei UI", 1, 15));

        textFieldPasswordConfirm = new JPasswordField();
        textFieldPasswordConfirm.setBounds(30, 215, 280, 30);
        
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
        textFieldPasswordConfirm.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jTextFieldPasswordConfirmActionPerformed(evt);
            }
        });
        
        panelIn.add(textFieldPassword);
        panelIn.add(textFieldEmail);
        panelIn.add(textFieldPasswordConfirm);
        panelIn.add(labelPassword);
        panelIn.add(labelEmail);
        panelIn.add(labelPasswordConfirm);

        JLabel labelNote = new JLabel("Note : Only @gmail.com can be used.");
        //labelEmail.setFont(FontTWCENMT.deriveFont(1).deriveFont((float)18));
        labelNote.setBounds(50, 340, 500, 40);
        labelNote.setForeground(new Color(233, 0, 0));
        labelNote.setFont(new java.awt.Font("Microsoft YaHei UI", 1, 15));
        
        JButton buttonConfirm = new JButton("Confirm");
        buttonConfirm.setBackground(new Color(41, 126, 255));
        //buttonOk.setFont(FontTWCENMT.deriveFont(1).deriveFont((float)18));
        buttonConfirm.setForeground(Color.WHITE);
        buttonConfirm.setBounds(80, 390, 280, 40);

        buttonConfirm.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ButtonConfirmActionPerformed(evt);
                }
        });

        

        panelButtom.add(buttonReturn);
        panelButtom.add(buttonConfirm);
        panelButtom.add(panelIn);
        panelButtom.add(labelRegister);
        panelButtom.add(labelNote);
        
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
            java.util.logging.Logger.getLogger(Register.class.getName()).log(java.util.logging.Level.SEVERE,
                    null, ex);
        }
    }

    private void ButtonReturnActionPerformed(java.awt.event.ActionEvent evt) {
        Login login = new Login();
        login.setVisible(true);
        dispose();
        }
    private void ButtonConfirmActionPerformed(java.awt.event.ActionEvent evt) {
        String EMAIL = textFieldEmail.getText();
        String PASSWORD = String.valueOf(textFieldPassword.getPassword()); // ใช้ getPassword() สำหรับ JPasswordField
        String PASSWORD_CONFIRM = String.valueOf(textFieldPasswordConfirm.getPassword()); // ใช้ getPassword() สำหรับ JPasswordField
        String NAME = EMAIL.split("@")[0];

       // ตรวจสอบ Email + PASSWORD 
    if (EMAIL.isEmpty() || PASSWORD.isEmpty()) {
        JOptionPane.showMessageDialog(this, "Please enter your Email or your Password");
        return;
    }
    if (NAME.length() <= 8 ) {
         JOptionPane.showMessageDialog(this, "Name before @ must be more than 8 characters");
            return;
    }
    // *** เพิ่ม: ตรวจสอบว่ารหัสผ่านและยืนยันรหัสผ่านตรงกัน ***
    if (!PASSWORD.equals(PASSWORD_CONFIRM)) {
        JOptionPane.showMessageDialog(this, "Password and Confirm Password do not match. Please try again.");
        return;
    }
    // if (Character.isLowerCase(PASSWORD.charAt(0))) {
    //     JOptionPane.showMessageDialog(this, "Please enter ");
    //         return;
    // }
    if(PASSWORD.length() < 8||Character.isLowerCase(PASSWORD.charAt(0)))
    {
        JOptionPane.showMessageDialog(this, "Please enter capital letters and 8 or more characters");
            return;
    }
        // รูปแบบพื้นฐาน: ต้องมี, '@gmail.com'
        if (!EMAIL.matches("^[a-zA-Z0-9._%+-]+@[gmail]+\\.[com]{2,}$")) {
            JOptionPane.showMessageDialog(this, "Invalid GMAIL format. Please ensure it contains '@gmail.com'");
            return;
        }
 
        try (FileWriter writer = new FileWriter("user.txt", true)) { // true = append ต่อท้าย
            writer.write(EMAIL + "," + PASSWORD + "\n");
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Error saving user data: " + e.getMessage());
    }

        Login login = new Login();
        login.setVisible(true);
        dispose();
    }
    private void jTextFieldEmailActionPerformed(java.awt.event.ActionEvent evt) {
        
    }
    private void jTextFieldPasswordActionPerformed(java.awt.event.ActionEvent evt) {
       
    }
    private void jTextFieldPasswordConfirmActionPerformed(java.awt.event.ActionEvent evt) {
       
    }
    public static void main(String[] args) {
        new Register();
    }
}