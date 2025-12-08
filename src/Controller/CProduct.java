package Controller;

import Model.MProduct;
import java.sql.*;

public class CProduct 
{
    private MProduct model;

    public CProduct() 
    {
        model = new MProduct();
    }
    public boolean addProduct(String pname, String type, String dosage, String manufacturer,String volume, int imprintCode, double price) 
    {
        return model.addProduct(pname, type, dosage, manufacturer, volume, imprintCode, price);
    }
    public ResultSet getAllProducts() throws SQLException 
    {
        return model.getAllProducts();
    }
    public boolean updateProduct(int id, String pname, String type, String dosage, String manufacturer,String volume, int imprintCode, double price) 
    {
        return model.updateProduct(id, pname, type, dosage, manufacturer, volume, imprintCode, price);
    }
    public boolean deleteProduct(int id)
    {
        return model.deleteProduct(id);
    }
    public ResultSet searchById(int id) throws SQLException 
    {
        return model.getProductById(id);
    }
}
