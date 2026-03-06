package com.klef.springbootControllerdemo;

  import org.springframework.stereotype.Controller;
  import org.springframework.web.bind.annotation.GetMapping;
  import org.springframework.web.bind.annotation.ResponseBody;
  import org.springframework.web.bind.annotation.RequestMapping;
  
@ Controller 
public class HomeController {
	@GetMapping("/")
	@ResponseBody
	
	public String Home()
	{
		return "<h1>welcome to Spring Boot Controller Demo</h1>";
	}
	@RequestMapping("/hello")
	@ResponseBody
	public String Hello() {
		return "say hello from springbootcontroller ";
	}
	

}
