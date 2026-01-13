package base;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.specification.RequestSpecification;
public class BaseRequest {
	
	public static RequestSpecification getRequestSpec(String baseURI) {
		return new RequestSpecBuilder()
				.setBaseUri(baseURI)
				.setContentType("application/json")
				.build();
				
	}
  
}






