package in.sp.main;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import in.sp.main.dao.UserDao;
import in.sp.main.entity.User;

@SpringBootApplication
public class SpringbootJdbcApplication implements CommandLineRunner{
	@Autowired
	public UserDao userdao;

	public static void main(String[] args) {
		SpringApplication.run(SpringbootJdbcApplication.class, args);
	
	}

	@Override
	public void run(String... args) throws Exception {
		// TODO Auto-generated method stub
//		User user=new User("ram","ram@gmail.com","kkr","male");
//		boolean status=userdao.insertUser(user);
//		if(status) {
//			System.out.println("insertion susccesful");
//		}else {
//			System.out.println("insertion unsusccesful");
//		}
		
		
//		User user=userdao.showusersbyemail("ram@gmail.com");
//		System.out.println("city:"+ user.getCity());
//		System.out.println("email:"+user.getEmail());
//		System.out.println("name:"+user.getName());
//		System.out.println("gender:"+user.getGender());
		List<User>list=userdao.getalluser();
		for(User user:list) {
			System.out.println("city:"+ user.getCity());
			System.out.println("email:"+user.getEmail());		
			System.out.println("name:"+user.getName());
			System.out.println("gender:"+user.getGender());
		}
	}

}
