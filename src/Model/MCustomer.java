package Model;

import java.sql.*;
import java.util.*;
import javax.swing.table.DefaultTableModel;

public class MCustomer 
{
    private Connection con;

    public MCustomer() 
    {
        con = DBConnection.createDBConnection();
    }
    public DefaultTableModel loadCustomers() 
    {
        DefaultTableModel tableModel = new DefaultTableModel();
        try 
        {
            Statement stmt = con.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM customer");
            ResultSetMetaData meta = rs.getMetaData();
            int count = meta.getColumnCount();

            for (int i = 1; i <= count; i++) 
            {
                tableModel.addColumn(meta.getColumnName(i));
            }

            while (rs.next()) 
            {
                Vector<String> row = new Vector<>();
                for (int i = 1; i <= count; i++) 
                {
                    row.add(rs.getString(i));
                }
                tableModel.addRow(row);
            }
        }
        catch (SQLException ex) 
        {
        }
        return tableModel;
    }
    public boolean insertCustomer(String name, String address, String tel, String gender) 
    {
        try 
        {
            Statement stmt = con.createStatement();
            String query = "INSERT INTO customer(name, address, tel, gender) VALUES ('" +
                            name + "', '" + address + "', '" + tel + "', '" + gender + "')";
            return stmt.executeUpdate(query) == 1;
        } 
        catch (SQLException ex) 
        {
            return false;
        }
    }
    public boolean updateCustomer(int id, String name, String address, String tel, String gender) 
    {
        try
        {
            Statement stmt = con.createStatement();
            String query = "UPDATE customer SET name='" + name + "', address='" + address +
                           "', tel='" + tel + "', gender='" + gender + "' WHERE id=" + id;
            return stmt.executeUpdate(query) == 1;
        } 
        catch (SQLException ex) 
        {
            return false;
        }
    }
    public boolean deleteCustomer(int id) 
    {
        try 
        {
            Statement stmt = con.createStatement();
            String query = "DELETE FROM customer WHERE id=" + id;
            return stmt.executeUpdate(query) == 1;
        } 
        catch (SQLException ex) 
        {
            return false;
        }
    }

    public ResultSet findCustomerById(int id) 
    {
        try 
        {
            Statement stmt = con.createStatement();
            return stmt.executeQuery("SELECT * FROM customer WHERE id=" + id);
        } 
        catch (SQLException ex) 
        {
            return null;
        }
    }
}
