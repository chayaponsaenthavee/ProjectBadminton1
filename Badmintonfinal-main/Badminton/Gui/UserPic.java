package Gui;
import java.awt.*;
import java.io.File;
import javax.swing.*;

public class UserPic extends JFrame {
    private Font FontITCKRIST;
    private Font FontTWCENMT;
    
    // ประกาศ JLabel เป็น Instance Variable เพื่อให้ initComponents ใช้งานได้
    private JLabel labelImage = new JLabel(); 
    

    public UserPic() {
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
        panelMain.setPreferredSize(new Dimension(550, 700)); // ปรับขนาดให้เต็ม JFrame
        panelMain.setBackground(new Color(152, 154, 252));
        add(panelMain);

        // *** 1. PANEL ส่วนบน (สำหรับชื่อและรูปภาพ) ***
        // ให้ใช้ BoxLayout เพื่อจัดให้ชื่ออยู่ด้านบนและรูปภาพอยู่ด้านล่าง
        JPanel panelTop = new JPanel();
        panelTop.setLayout(new BoxLayout(panelTop, BoxLayout.Y_AXIS));
        panelTop.setMaximumSize(new Dimension(1000,1000));
        panelTop.setBackground(Color.BLUE);
        panelTop.setOpaque(false);
        
        // ** Container สำหรับชื่อ (Title) **
        JPanel panelTitle = new JPanel(new FlowLayout(FlowLayout.CENTER, 0, 30));
        panelTitle.setOpaque(false); // ให้มองทะลุเห็นสีพื้นหลัง
        panelTitle.setAlignmentX(Component.CENTER_ALIGNMENT); // จัดให้อยู่กลางตามแนวนอน
        
        JLabel labelBadmintonBooking = new JLabel("Badminton Booking");
        labelBadmintonBooking.setForeground(new Color(233, 235, 142));
        labelBadmintonBooking.setFont(new java.awt.Font("Microsoft YaHei UI", 1, 30));
        panelTitle.add(labelBadmintonBooking);
        panelTop.add(panelTitle); // เพิ่มชื่อเข้าไปใน panelTop

        // ** Container สำหรับรูปภาพ **
        try {
    // โหลดรูปภาพโดยใช้ Class Loader (แนะนำสำหรับรูปภาพที่อยู่ภายในโปรเจกต์)
    // /Photo/court.png คือพาธที่อ้างอิงจาก Root ของ Classpath 
    // (มักจะเป็นโฟลเดอร์ src หรือโฟลเดอร์ที่มีไฟล์ .class อยู่)
    java.net.URL imageUrl = getClass().getResource("/Photo/court.png");

    if (imageUrl != null) {
        ImageIcon img = new ImageIcon(imageUrl);
        Image image = img.getImage();
        Image newimg = image.getScaledInstance(450, 450, java.awt.Image.SCALE_SMOOTH);
        img = new ImageIcon(newimg);
        labelImage.setIcon(img);
        labelImage.setAlignmentX(Component.CENTER_ALIGNMENT);
        panelTop.add(labelImage);
    } else {
        // หากหา URL ของรูปภาพไม่เจอ
        System.err.println("Error loading image: Resource not found at /Photo/court.png");
        labelImage.setText("Image not found (Resource)");
    }

} catch (Exception e) {
    System.err.println("Error processing image: " + e.getMessage());
    labelImage.setText("Image not found (Error)"); 
}

        // *** 2. PANEL ส่วนล่าง (สำหรับปุ่ม OK และ Return) ***
        // ใช้ FlowLayout เพื่อจัดปุ่มให้อยู่กึ่งกลางและมีช่องไฟ
        JPanel panelButtons = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 30)); 
        panelButtons.setMaximumSize(new Dimension(550, 100)); // กำหนดความสูงเพื่อให้ BoxLayout จัดสรรพื้นที่
        panelButtons.setBackground(new Color(152, 154, 252));
        panelButtons.setAlignmentX(Component.CENTER_ALIGNMENT); // จัดให้อยู่กลางตามแนวนอน
        
        JButton buttonOk = new JButton("OK");
        buttonOk.setBackground(new Color(41, 126, 255));
        buttonOk.setForeground(Color.WHITE);
        buttonOk.setPreferredSize(new Dimension(200, 40)); // กำหนดขนาดที่ชัดเจน
        // ❌ ลบ buttonOk.setBounds(...) ออก เพราะใช้ FlowLayout แล้ว

        buttonOk.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ButtonOkActionPerformed(evt);
                }
        });

        JButton buttonReturn = new JButton("Return");
        buttonReturn.setBackground(new Color(41, 126, 255));
        buttonReturn.setForeground(Color.WHITE);
        buttonReturn.setPreferredSize(new Dimension(200, 40)); // กำหนดขนาดที่ชัดเจน
        // ❌ ลบ buttonReturn.setBounds(...) ออก เพราะใช้ FlowLayout แล้ว

        buttonReturn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ButtonReturnActionPerformed(evt);
            }
        });

        // 3. เพิ่มปุ่มใน panelButtons
        panelButtons.add(buttonReturn);
        panelButtons.add(buttonOk);
        
        // 4. เพิ่ม Panel ทั้งสองส่วนลงใน panelMain (เรียงจากบนลงล่าง)
        panelMain.add(panelTop);
        panelMain.add(panelButtons); // เพิ่ม Panel ปุ่มเข้ามาแทน panelButtom เดิม
        panelMain.add(Box.createVerticalStrut(10));

        revalidate();
        repaint();

    }
    
    // ... (เมท็อด setUpFont, setUpLookAndFeel, main อยู่ที่เดิม)
    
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
            java.util.logging.Logger.getLogger(UserPic.class.getName()).log(java.util.logging.Level.SEVERE,
                    null, ex);
        }
    }

     private void ButtonReturnActionPerformed(java.awt.event.ActionEvent evt) {
        Login login = new Login();
        login.setVisible(true);
        dispose();
        }
    private void ButtonOkActionPerformed(java.awt.event.ActionEvent evt) {
        Court court = new Court();
        court.setVisible(true);
        dispose();
        }

    public static void main(String[] args) {
        new UserPic();
    }
}