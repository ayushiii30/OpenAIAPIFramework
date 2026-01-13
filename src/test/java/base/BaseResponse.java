package base;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.specification.ResponseSpecification;
import static org.hamcrest.Matchers.*;


//this class holds common response validation logic 

public class BaseResponse {
	
	public static ResponseSpecification getResponseSpec(int statusCode)
	{
		return new ResponseSpecBuilder()
				.expectStatusCode(statusCode)
				.expectBody("id",notNullValue())
				.build();
	}
}





