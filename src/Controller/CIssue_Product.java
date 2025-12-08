package Controller;

import Model.MIssue_Product;
import java.sql.*;

public class CIssue_Product 
{
    private MIssue_Product model;

    public CIssue_Product() 
    {
        model = new MIssue_Product();
    }
    public ResultSet loadData() throws SQLException 
    {
        return model.loadIssuedProducts();
    }
    public boolean issue(String cid, String pid, String date, int volume, double price) throws SQLException 
    {
        return model.issueProduct(cid, pid, date, volume, price);
    }
    public ResultSet getCustomerName(String cid) throws SQLException 
    {
        return model.getCustomer(cid);
    }
    public ResultSet getProductInfo(String pid) throws SQLException 
    {
        return model.getProduct(pid);
    }
}
