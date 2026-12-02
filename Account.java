import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.security.PublicKey;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class Account extends JFrame {
    JFrame f = new JFrame("Register Form");
    JLabel lblUsername = new JLabel("Username");
    JTextField tfUsername = new JTextField(10);
    JLabel lblPassword = new JLabel("Password");
    JPasswordField jPasswordField = new JPasswordField(10);
    JLabel lblCountry = new JLabel("Country");
    JComboBox cboCountry = new JComboBox();
    JRadioButton btnFemale = new JRadioButton("Female");
    JRadioButton btnMale = new JRadioButton("Male");
    ButtonGroup buttonGroup = new ButtonGroup();
    JButton btnRegister = new JButton("Register");
    JButton btnUpdate = new JButton("Update");
    JButton btnDelete = new JButton("Delete");
    Connection conn;
    Statement stmt;
    public Account(){
        Container cont = f.getContentPane();
        cont.add(lblUsername);
        cont.add(tfUsername);
        cont.add(lblPassword);
        cont.add(jPasswordField);
        cont.add(lblCountry);
        cont.add(cboCountry);
        cboCountry.addItem("Vietnam");
        cboCountry.addItem("Thailand");
        buttonGroup.add(btnFemale);
        buttonGroup.add(btnMale);
        cont.add(btnFemale);
        cont.add(btnMale);
        cont.add(btnRegister);
        cont.add(btnUpdate);
        cont.add(btnDelete);
        btnRegister.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    Class.forName("com.mysql.cj.jdbc.Driver");
                    conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/facebook","root","");
                    stmt = conn.createStatement();
                    String gender="";
                    if(btnFemale.isSelected()) gender= btnFemale.getText();
                    if(btnMale.isSelected()) gender = btnMale.getText();
                    int records = stmt.executeUpdate("Insert into account values('"+tfUsername.getText()+"','"+jPasswordField.getPassword()+"','"+cboCountry.getSelectedItem().toString()+"','"+gender +"')");
                    JOptionPane.showMessageDialog(null,"records="+records);
                    conn.close();
                    stmt.close();
                }
                catch (Exception ex){
                    ex.printStackTrace();
                }
            }
        });
        btnUpdate.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    Class.forName("com.mysql.cj.jdbc.Driver");
                    conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/facebook","root","");
                    stmt = conn.createStatement();
                    String gender="";
                    if(btnFemale.isSelected()) gender= btnFemale.getText();
                    if(btnMale.isSelected()) gender = btnMale.getText();
                    int records = stmt.executeUpdate("Update account set password='" + new String(jPasswordField.getPassword()) + "', country='" + cboCountry.getSelectedItem() + "', gender='" + gender + "' where username='" + tfUsername.getText() + "'");
                    if(records>0) JOptionPane.showMessageDialog(null,"success");
                    conn.close();
                    stmt.close();
                }
                catch (Exception ex){

                }
            }
        });
        btnDelete.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    Class.forName("com.mysql.cj.jdbc.Driver");
                    conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/facebook", "root", "");
                    stmt = conn.createStatement();

                    int records = stmt.executeUpdate("Delete from account where username='" + tfUsername.getText() + "'");
                    JOptionPane.showMessageDialog(null, "records=" + records);

                    stmt.close();
                    conn.close();
                }
                catch (Exception ex){

                }
            }
        });
        f.setLayout(new GridLayout(6,2));
        f.setSize(500,400);
        f.setVisible(true);
    }
    public static void main(String args[]){
        new Account();
    }
}
