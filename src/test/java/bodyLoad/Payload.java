package bodyLoad;

public class Payload {

		
	public static String getLoginBody(String name, String pass) {
		
		
		return "{\"userEmail\": \""+name+"\", \"userPassword\": \""+pass+"\"}";
	}
	
	public static String getOrder(String country, String productId) {
		
		String order = "{\"orders\":[{\""+country+"\":\"India\",\"productOrderedId\":\""+productId+"\"}]}";
		
		return order;
	}
	
	
	
}
