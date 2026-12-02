import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class Login extends JFrame {
    JFrame f = new JFrame("Register Form");
    JLabel lblUsername = new JLabel("Username");
    JTextField tfUsername = new JTextField(10);
    JLabel lblPassword = new JLabel("Password");
    JPasswordField jPasswordField = new JPasswordField(10);
    JButton btnLogin = new JButton("Login");
    Connection conn;
    Statement stmt;
    ResultSet rs;
    public Login(){
        f.setLayout(new GridLayout(3,2));
        f.add(lblUsername);
        f.add(tfUsername);
        f.add(lblPassword);
        f.add(jPasswordField);
        f.add(btnLogin);
        btnLogin.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try{
                    Class.forName("com.mysql.cj.jdbc.Driver");
                    conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/facebook", "root", "");
                    stmt = conn.createStatement();
                    JOptionPane.showMessageDialog(null,"Select * from account where username ='"+tfUsername.getText()+"' and Password='"+jPasswordField.getText()+"' ");
                    rs = stmt.executeQuery("Select * from account where username ='"+tfUsername.getText()+"' and Password='"+jPasswordField.getText()+"' ");
                    if(rs.next()){
                        String user = rs.getString("username");
                        JOptionPane.showMessageDialog(null, user);
                        Index obj = new Index();
                        obj.setVisible(true);
                        setVisible(false);
                    }
                    else
                    {
                        JOptionPane.showMessageDialog(null, "Login fail");
                    }


                }catch (Exception exception){
                    exception.printStackTrace();
                }
            }
        });
        f.setSize(300,200);
        f.setVisible(true);

    }

    public static void main(String args[]){
        new Login();
    }
}
