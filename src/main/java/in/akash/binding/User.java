package in.akash.binding;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class User {
		
	@NotNull
	@Size(min = 3, max = 10)
	private String name;
	
	@NotNull
	@Size(min = 3, max = 50)
	private String email;
	
	@NotNull
	@Size(min = 3, max = 10)
	private String password;
	
	@NotNull
	@Size(min = 3, max = 10)
	private String gender;
	
	@NotNull
	@Size(min = 3, max = 10)
	private String phone;

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public String getGender() {
		return gender;
	}

	public void setGender(String gender) {
		this.gender = gender;
	}

	public String getPhone() {
		return phone;
	}

	public void setPhone(String phone) {
		this.phone = phone;
	}

	@Override
	public String toString() {
		return "User [name=" + name + ", email=" + email + ", password=" + password + ", gender=" + gender + ", phone="
				+ phone + "]";
	}

	
}
