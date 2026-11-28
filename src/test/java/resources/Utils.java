package resources;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.PrintStream;
import java.util.Properties;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.filter.log.RequestLoggingFilter;
import io.restassured.filter.log.ResponseLoggingFilter;
import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class Utils {
	public static RequestSpecification req;

	public RequestSpecification requestSpecification() throws IOException {
		if(req == null) {
		FileOutputStream f = new FileOutputStream("logging.txt");
		PrintStream log = new PrintStream(f);
		req = new RequestSpecBuilder().setBaseUri(getGlobaValue("baseURL")).addQueryParam("key", "qaclick123").
				addFilter(RequestLoggingFilter.logRequestTo(log)).addFilter(ResponseLoggingFilter.logResponseTo(log))
				.setContentType(ContentType.JSON).build();
		return req;
		}
		return req;
	}
	
	public static String getGlobaValue(String key) throws IOException {
		
		Properties p = new Properties();
		FileInputStream fis = new FileInputStream("C:\\Users\\DELL\\eclipse-workspace2\\APIFramework\\src\\test\\java\\resources\\global.properties");
		p.load(fis);
		String property = p.getProperty(key);
		return property;
	}
	
	public String getJsonPath(Response response, String key) {
		String res = response.asString();
		JsonPath js = new JsonPath(res);
		String Key = js.getString(key);
		return Key;
		
	}
}
