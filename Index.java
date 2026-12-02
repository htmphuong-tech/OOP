import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.*;

public class Index extends JFrame {
    JTextField tfSearch = new JTextField(10);
    JButton btnAll = new JButton("All");
    Connection conn;
    Statement stmt;
    ResultSet rs;
    ResultSetMetaData rsmd;
    JTable tbAccount;
    private JScrollPane scrollSV;

    String[] colName= {"Username","Pass","Country","Gender"};
    DefaultTableModel tb = new DefaultTableModel(colName,0);
    public Index(){
        Container cont =this.getContentPane();
        cont.add(tfSearch);
        cont.add(btnAll);
        btnAll.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try{
                    Class.forName("com.mysql.cj.jdbc.Driver");
                    conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/facebook", "root", "");
                    stmt = conn.createStatement();
                    tb.setColumnIdentifiers(colName);
                    rs = stmt.executeQuery("select * from account");
                    rsmd = rs.getMetaData();
                    int col = rsmd.getColumnCount();
                    JOptionPane.showMessageDialog(null,col);
                    while(rs.next()){
                        Object[] obj =new Object[col];
                        for(int i=0;i<col;i++) obj[i]= rs.getObject(i+1);
                        tb.addRow(obj);
                    }
                    tbAccount.setModel(tb);
                }
                catch (Exception ex){
                    ex.printStackTrace();
                }
            }
        });
        tbAccount = new JTable();
        cont.add(tbAccount);
        scrollSV = new JScrollPane(tbAccount);
        cont.add(scrollSV);
        setSize(400,300);
        setLayout(new FlowLayout());
        pack();
        setVisible(true);

    }
    public static void main(String args[]){
        new Index();
    }
}
