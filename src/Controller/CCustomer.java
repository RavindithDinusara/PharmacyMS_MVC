package Controller;

import Model.MCustomer;
import javax.swing.table.DefaultTableModel;
import java.sql.ResultSet;

public class CCustomer 
{
    MCustomer model;

    public CCustomer() 
    {
        model = new MCustomer();
    }
    public DefaultTableModel getAllCustomers()
    {
        return model.loadCustomers();
    }
    public boolean addCustomer(String name, String address, String tel, String gender) 
    {
        return model.insertCustomer(name, address, tel, gender);
    }
    public boolean editCustomer(int id, String name, String address, String tel, String gender) 
    {
        return model.updateCustomer(id, name, address, tel, gender);
    }
    public boolean removeCustomer(int id) 
    {
        return model.deleteCustomer(id);
    }
    public ResultSet searchCustomer(int id) 
    {
        return model.findCustomerById(id);
    }
}
