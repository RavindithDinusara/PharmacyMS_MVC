package Model;

import java.sql.*;

public class MProduct {
    private Connection con;

    public MProduct() 
    {
        con = DBConnection.createDBConnection();
    }
    public boolean addProduct(String pname, String type, String dosage, String manufacturer,String volume, int imprintCode, double price) 
    {
        try 
        {
            Statement stmt = con.createStatement();
            String query = "INSERT INTO product(pname, type, dosage, manufacturer, volume, imprint_code, price) VALUES ('"+ pname + "', '" + type + "', '" + dosage + "', '" + manufacturer + "', '" + volume + "', "+ imprintCode + ", " + price + ")";
            return stmt.executeUpdate(query) == 1;
        } 
        catch (SQLException ex) 
        {
            return false;
        }
    }
    public ResultSet getAllProducts() throws SQLException 
    {
        Statement stmt = con.createStatement();
        return stmt.executeQuery("SELECT * FROM product");
    }
    public boolean updateProduct(int id, String pname, String type, String dosage, String manufacturer,String volume, int imprintCode, double price) 
    {
        try 
        {
            Statement stmt = con.createStatement();
            String query = "UPDATE product SET pname = '" + pname + "', type = '" + type + "', dosage = '" + dosage+ "', manufacturer = '" + manufacturer + "', volume = '" + volume + "', imprint_code = "+ imprintCode + ", price = " + price + " WHERE id = " + id;
            return stmt.executeUpdate(query) == 1;
        } 
        catch (SQLException ex) 
        {
            return false;
        }
    }
    public boolean deleteProduct(int id) 
    {
        try 
        {
            Statement stmt = con.createStatement();
            String query = "DELETE FROM product WHERE id = " + id;
            return stmt.executeUpdate(query) == 1;
        } 
        catch (SQLException ex) 
        {
            return false;
        }
    }
    public ResultSet getProductById(int id) throws SQLException 
    {
        Statement stmt = con.createStatement();
        return stmt.executeQuery("SELECT * FROM product WHERE id = " + id);
    }
}
