package in.sp.main.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import in.sp.main.entity.User;

@Repository
public class UserDao {
	
	@Autowired
	private JdbcTemplate jdbcTemplate;
	
	public boolean insertUser(User user) {
		boolean status=false;
		try {
		String inser_sql="INSERT INTO users(name,email,city,gender) VALUES(?,?,?,?)";
		
		int cnt=jdbcTemplate.update(inser_sql,user.getName(),user.getEmail(),user.getCity(),user.getGender());
		if(cnt>0) {
			status=true;
			System.out.print("insertion completed");
			
		}else {
			status=false;
		}
		
		}
		catch(Exception e) {
			status=false;
			e.printStackTrace();
		}
		return status;
	}
	
	
	public User showusersbyemail(String email) {
		
			String select_sql="SELECT * FROM users WHERE email=?";
			return jdbcTemplate.queryForObject("select_sql", new userRowMapper(),email);
		

}
	public List<User> getalluser() {
		
		String select_sql_all="SELECT * FROM users";
		return jdbcTemplate.query("select_sql_all", new userRowMapper());
		
	}
	public static final class userRowMapper implements RowMapper<User> {

		@Override
		public User mapRow(ResultSet rs, int rowNum) throws SQLException {
			User user=new User();
			user.setName(rs.getString("name"));
			user.setEmail(rs.getString("email"));
			user.setCity(rs.getString("city"));
			user.setGender(rs.getString("gender"));
			// TODO Auto-generated method stub
			return user;
		}

		

		
		
	
}
	}
