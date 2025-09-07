package com.app.shopping;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class LoginTestController {
	@GetMapping("/index")
	public String index() {
		return "index";
	}
}
