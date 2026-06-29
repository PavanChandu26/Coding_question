package JDbcconnection;

public class Jdbcexample {
	private static final String url = "jdbc:mysql://localhost:3306/Employee";
	private static final String usersname = "root";
	private static final String password = "root";

	public static void main(String[] args) {
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
		}
		catch(ClassNotFoundException e) {
			e.printStackTrace();		
		}
		
try {
	
}
	}

}
