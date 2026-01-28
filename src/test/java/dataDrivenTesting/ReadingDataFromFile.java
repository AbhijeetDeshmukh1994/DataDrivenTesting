package dataDrivenTesting;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Collection;
import java.util.Properties;
import java.util.Set;

public class ReadingDataFromFile {

	public static void main(String[] args) throws IOException {
		
		FileInputStream file = new FileInputStream("D:\\WorkSpace\\DataDrivenTesting\\config.properties");
		
		Properties properties = new Properties();
		
		properties.load(file);
		
		String url = properties.getProperty("appUrl");
		
		String email = properties.getProperty("email");
		
		String password = properties.getProperty("password");
		
		String orderid = properties.getProperty("orderid");
		
		String customerid = properties.getProperty("customerid");
		
		System.out.println(url+" "+email+" "+password+" "+orderid+" "+customerid+" ");
		
		Set<String> keys1 = properties.stringPropertyNames();
		
		System.out.println(keys1);
		
		Set<Object> keys2 = properties.keySet();
		
		System.out.println(keys2);
		
		Collection<Object> values = properties.values();
		
		System.out.println(values);
		
		file.close();

	}

}
