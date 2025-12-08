package Model;

import java.sql.*;

public class MIssue_Product 
{
    private Connection con;

    public MIssue_Product() 
    {
        con = DBConnection.createDBConnection();
    }
    public ResultSet loadIssuedProducts() throws SQLException 
    {
        Statement stmt = con.createStatement();
        String query = "SELECT i.id, m.name, b.pname, i.issue_date, i.volume, i.total_price " +
                       "FROM issueproduct i " +
                       "JOIN customer m ON i.customer_id = m.id " +
                       "JOIN product b ON i.product_id = b.id";
        return stmt.executeQuery(query);
    }
    public boolean issueProduct(String cid, String pid, String date, int volume, double totalPrice) throws SQLException 
    {
        Statement stmt = con.createStatement();

        ResultSet rs = stmt.executeQuery("SELECT volume FROM product WHERE id = " + pid);
        if (!rs.next() || rs.getInt("volume") < volume) 
        {
            return false;
        }
        
        String insertQuery = "INSERT INTO issueproduct(customer_id, product_id, issue_date, volume, total_price) VALUES ('" +cid + "', '" + pid + "', '" + date + "', " + volume + ", " + totalPrice + ")";
        int result = stmt.executeUpdate(insertQuery);

        stmt.executeUpdate("UPDATE product SET volume = volume - " + volume + " WHERE id = " + pid);
        return result == 1;
    }
    public ResultSet getCustomer(String cid) throws SQLException 
    {
        Statement stmt = con.createStatement();
        return stmt.executeQuery("SELECT * FROM customer WHERE id = '" + cid + "'");
    }
    public ResultSet getProduct(String pid) throws SQLException 
    {
        Statement stmt = con.createStatement();
        return stmt.executeQuery("SELECT * FROM product WHERE id = '" + pid + "'");
    }
}

