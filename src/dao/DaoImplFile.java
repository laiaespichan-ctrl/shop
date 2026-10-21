package dao;

import java.io.*;
import java.util.ArrayList;
import model.*;

public class DaoImplFile implements Dao {

	@Override
	public void connect() {
		// TODO Auto-generated method stub
	}

	@Override
	public void disconnect() {
		// TODO Auto-generated method stub
	}

	@Override
	public Employee getEmployee(int employeeId, String password) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public ArrayList<Product> getInventory() {
		ArrayList<Product> inventory = new ArrayList<Product>();

		File f = new File("files/inputInventory.txt");

		try {
			FileReader fr = new FileReader(f);
			BufferedReader br = new BufferedReader(fr);

			String line = br.readLine();

			while (line != null) {
				String[] sections = line.split(";");

				String name = "";
				double wholesalerPrice = 0.0;
				int stock = 0;

				for (int i = 0; i < sections.length; i++) {
					String[] data = sections[i].split(":");

					switch (i) {
					case 0:
						name = data[1];
						break;

					case 1:
						wholesalerPrice = Double.parseDouble(data[1]);
						break;

					case 2:
						stock = Integer.parseInt(data[1]);
						break;

					default:
						break;
					}
				}
				inventory.add(new Product(name, new Amount(wholesalerPrice), true, stock));

				line = br.readLine();
			}
			br.close();

		} catch (IOException e) {
			e.printStackTrace();
		}
		return inventory;
	}

	@Override
	public boolean writeInventory(ArrayList<Product> inventory) {
		File f = new File("files/outputInventory.txt");

		try {
			FileWriter fw = new FileWriter(f);

			for (Product p : inventory) {
				fw.write("Product:" + p.getName() + ";Wholesaler Price:" + p.getWholesalerPrice().getValue() + ";Stock:"
						+ p.getStock() + ",\n");
			}

			fw.close();
			return true;

		} catch (IOException e) {
			return false;
		}
	}
}