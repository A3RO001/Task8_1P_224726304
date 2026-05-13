package web.service;

/**
 * Business logic to handle login functions.
 * 
 * @author Anay jayakumar.
 */
public class LoginService {

	/**
	 * Static method returns true for successful login, false otherwise.
	 * @param username
	 * @param password
	 * @return
	 */
	public static boolean login(String username, String password, String dob) {
		// Match a fixed user name and password.
		//
		if ("anay".equals(username) && "anay_pass".equals(password)) {
			return true;
		}
		return false;
	}
	
	
}
