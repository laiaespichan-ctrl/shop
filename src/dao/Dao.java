package dao;
import java.util.ArrayList;
import model.Employee;
import model.Product;

public interface Dao {
	
	public void connect();

	public void disconnect();

	public Employee getEmployee(int employeeId, String password);
	// get inventory y write inventory
	ArrayList<Product> getInventory();
    boolean writeInventory (ArrayList<Product>inventory);
}

