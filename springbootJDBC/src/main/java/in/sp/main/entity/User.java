package in.sp.main.entity;

public class User {
	private String name;
	private String email;
	private String city;
	private String gender;
	public String getName() {
		return name;
	}
	public User(String name,String email,String city,String gender) {
		this.name=name;
		this.email=email;
		this.city=city;
		this.gender=gender;
		
	}
	public User() {}
	public void setName(String name) {
		this.name = name;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getCity() {
		return city;
	}
	public void setCity(String city) {
		this.city = city;
	}
	public String getGender() {
		return gender;
	}
	public void setGender(String gender) {
		this.gender = gender;
	}
	

}
