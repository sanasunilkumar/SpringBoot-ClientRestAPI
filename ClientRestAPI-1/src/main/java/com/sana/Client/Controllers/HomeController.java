package com.sana.Client.Controllers;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.client.RestTemplate;

import com.sana.Client.Model.user;

@Controller
public class HomeController {

	@GetMapping("/delete")
	public String DeleteRecord() {
	    RestTemplate obj = new RestTemplate();
	    obj.delete("http://localhost:8080/sana/users/5");
	    return "home"; // After delete, go back to home page
	}

	
}
