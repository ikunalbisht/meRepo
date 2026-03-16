package pojoPack;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import lombok.Data;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class Cordinates {
	
	private double lat;
	private double lng;
	

}
