package pojoPack;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.Data;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class CourseInfo {
	
	@JsonProperty("courseTitle")
	private String courseTitle;
	
	@JsonProperty("price")
	private String price;
	

}
