package base;
import io.restassured.RestAssured;
import org.testng.annotations.BeforeClass;
import utils.ConfigReader;
public class BaseTest {
	
	@BeforeClass
	public void setup() {
		
		String baseUri = System.getenv("BASE_URI");
		if(baseUri==null || baseUri.isEmpty()) {
			throw new RuntimeException("BASE_URI environment variable is not set!");
		}
		RestAssured.baseURI = baseUri;
	}
}
