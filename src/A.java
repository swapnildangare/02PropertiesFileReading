 
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class A {
public static void main(String[] args) throws IOException {
	
	FileInputStream fis=new FileInputStream("abcd.properties");
	
	Properties prop=new Properties();
	
	prop.load(fis);
	
	String val=prop.getProperty("url");
	
	System.out.println(val);
	
	}
}
