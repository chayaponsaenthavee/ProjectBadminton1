package Gui;
import java.awt.*;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import javax.swing.*;

public class HistoryBooking extends JFrame {

    private static final int FRAME_WIDTH = 550;
    private static final int FRAME_HEIGHT = 700; 
    private static final Color MAIN_BLUE = new Color(152, 154, 252);
    private static final Color ACCENT_YELLOW = new Color(233, 235, 142);
    private static final Color BUTTON_BLUE = new Color(41, 126, 255);
    
    // กำหนดตำแหน่งไฟล์ที่ Court.java ใช้บันทึก
    private static final String BOOKING_FILE = System.getProperty("user.dir") + File.separator + "Booking.txt";

    public HistoryBooking() {
        setUpLookAndFeel();

        setTitle("Last Booking"); // เปลี่ยนชื่อหน้าต่างให้ตรงกับวัตถุประสงค์ใหม่
        setResizable(false);
        // ใช้ DISPOSE_ON_CLOSE เพื่อปิดหน้าต่างนี้โดยไม่ปิดโปรแกรมหลัก
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE); 
        setSize(new Dimension(FRAME_WIDTH, FRAME_HEIGHT));
        setLocationRelativeTo(null);
        
        initComponents();
        setVisible(true); // ทำให้เฟรมแสดงผล
    }

    private void initComponents() {
        JPanel panelMain = new JPanel(new BorderLayout());
        panelMain.setBackground(MAIN_BLUE);
        add(panelMain);

        // --- ส่วนบน (Header) ---
        JPanel panelTop = new JPanel(new FlowLayout(FlowLayout.CENTER, 0, 30));
        panelTop.setBackground(MAIN_BLUE);

        // เปลี่ยนข้อความหัวข้อ
        JLabel labelBadmintonBooking = new JLabel("Latest Booking");
        labelBadmintonBooking.setForeground(ACCENT_YELLOW);
        labelBadmintonBooking.setFont(new Font("Microsoft YaHei UI", Font.BOLD, 30)); 
        panelTop.add(labelBadmintonBooking);

        // --- ส่วนกลาง (Content - แสดงประวัติ) ---
        JPanel panelCenter = new JPanel(new BorderLayout());
        panelCenter.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        // JTextArea สำหรับแสดงเนื้อหา
        JTextArea historyArea = new JTextArea();
        historyArea.setEditable(false);
        historyArea.setLineWrap(true); 
        historyArea.setWrapStyleWord(true);
        historyArea.setFont(new Font("Microsoft YaHei UI", Font.PLAIN, 16)); // ปรับฟอนต์ให้อ่านง่ายขึ้น
        
        JScrollPane scrollPane = new JScrollPane(historyArea);
        scrollPane.setPreferredSize(new Dimension(FRAME_WIDTH - 40, FRAME_HEIGHT - 180));
        
        // อ่านและแสดงผล
        readAndDisplayHistory(historyArea); 
        
        panelCenter.add(scrollPane, BorderLayout.CENTER);
        
        // --- ส่วนล่าง (Button) ---
        JPanel panelBottom = new JPanel();
        panelBottom.setLayout(new FlowLayout(FlowLayout.CENTER, 0, 20));
        panelBottom.setBackground(Color.WHITE); 
        
        JButton buttonClose = new JButton("CLOSE");
        buttonClose.setBackground(BUTTON_BLUE);
        buttonClose.setForeground(Color.WHITE);
        buttonClose.setFont(new Font("Microsoft YaHei UI", Font.BOLD, 18));
        buttonClose.setPreferredSize(new Dimension(200, 40));
        
        buttonClose.addActionListener(e -> dispose()); // ปิดหน้าต่างนี้
        
        panelBottom.add(buttonClose);

        // จัดวางทั้งหมดใน panelMain
        panelMain.add(panelTop, BorderLayout.NORTH);
        panelMain.add(panelCenter, BorderLayout.CENTER);
        panelMain.add(panelBottom, BorderLayout.SOUTH);
    }
    
    // เมธอดสำหรับอ่านไฟล์ Booking.txt (แก้ไขแล้ว)
    private void readAndDisplayHistory(JTextArea textArea) {
        File file = new File(BOOKING_FILE);
        
        if (!file.exists()) {
            textArea.setText("The booking history file (Booking.txt) was not found. Please try booking the field first.\n"
                           + "Expected File Location: " + file.getAbsolutePath());
            return;
        }

        String lastLine = null; // ตัวแปรสำหรับเก็บรายการจองล่าสุด
        int totalBookings = 0;
        
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (!line.trim().isEmpty()) { // ตรวจสอบไม่ให้เป็นบรรทัดว่าง
                    lastLine = line; // อ่านไปเรื่อย ๆ บรรทัดล่าสุดจะถูกเก็บไว้เสมอ
                    totalBookings++;
                }
            }
        } catch (IOException e) {
            textArea.setText("An error occurred while reading the file:\n" + e.getMessage());
            return;
        }
        
        // --- ส่วนแสดงผลลัพธ์ ---
        StringBuilder resultContent = new StringBuilder();
        
        if (lastLine != null) {
            resultContent.append("Your Booking History:\n\n");
            // แสดงผลรายการจองล่าสุด (ลำดับคือจำนวนรายการทั้งหมด)
            resultContent.append(String.format("Item %d: %s\n", totalBookings, lastLine));
        } else {
            resultContent.append("No reservations found in the file.");
        }
        
        textArea.setText(resultContent.toString());
        textArea.setCaretPosition(0); 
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
            System.err.println("Error setting LookAndFeel: " + ex.getMessage());
        }
    }
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new HistoryBooking());
    }
}