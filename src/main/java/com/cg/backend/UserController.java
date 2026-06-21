package com.cg.backend;

import java.sql.SQLException;
import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@CrossOrigin(origins="*")
public class UserController {
	 UserDao dao = new UserDao();

	    @GetMapping("/users")
	    public List<User> getUsers() throws SQLException {

	        return dao.fetchUser();

	    }

}
