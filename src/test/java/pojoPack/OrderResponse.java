package pojoPack;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import lombok.Data;

@Data
@JsonIgnoreProperties(ignoreUnknown = false)
public class OrderResponse {
	
	private List<String> orders;
	private List<String> productOrderId;
	private Object message;

}
