package pojo;


public class User {

	    private int id;
	    private String email;
	    private String username;
	    private String password;
	    private Name name;
	    private Address address;

	    public User() {
	    }

	    public User(int id, String email, String username,
	                String password, Name name, Address address) {
	        this.id = id;
	        this.email = email;
	        this.username = username;
	        this.password = password;
	        this.name = name;
	        this.address = address;
	    }

	    public int getId() {
	        return id;
	    }

	    public void setId(int id) {
	        this.id = id;
	    }

	    public String getEmail() {
	        return email;
	    }

	    public void setEmail(String email) {
	        this.email = email;
	    }

	    public String getUsername() {
	        return username;
	    }

	    public void setUsername(String username) {
	        this.username = username;
	    }

	    public String getPassword() {
	        return password;
	    }

	    public void setPassword(String password) {
	        this.password = password;
	    }

	    public Name getName() {
	        return name;
	    }

	    public void setName(Name name) {
	        this.name = name;
	    }

	    public Address getAddress() {
	        return address;
	    }

	    public void setAddress(Address address) {
	        this.address = address;
	    }
	

}
