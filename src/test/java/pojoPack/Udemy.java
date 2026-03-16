package pojoPack;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import lombok.Data;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class Udemy {
	
	private String instructor;
	private String url;
	private String services;
	private String expertise;
	private String linkedIn;
	private Courses courses;
	

}
