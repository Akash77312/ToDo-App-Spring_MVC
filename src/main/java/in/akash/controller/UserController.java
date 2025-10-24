package in.akash.controller;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import in.akash.binding.User;
import in.akash.entity.UserEntity;
import in.akash.repository.UserRepository;
import jakarta.validation.Valid;

@Controller
public class UserController {
	
	@Autowired
	private UserRepository repo;
	
	
	@GetMapping("/")
	public String loadForm(Model model) {
		model.addAttribute("user", new User());
		return "index";
	}
	
//	from submission
	@PostMapping("reg")
	public String handleSubmitBtn(@Valid User u,BindingResult result ,Model model) {
		System.out.println(u);
		
		UserEntity entity = new UserEntity();
		BeanUtils.copyProperties(u, entity);
		
		
		if(result.hasErrors()) {
			return "index";
		}else {
			repo.save(entity);
			model.addAttribute("msg","Student Save.");
		}
		return "login";
	}
	
	@GetMapping("/login")
    public String showLoginPage() {
        // This returns login.html from src/main/resources/templates/
        return "login";
    }
	
	@PostMapping("/login")
	public String handleLogin(String email, String password, Model model) {
		System.out.println(email);
		System.out.println(password);
		
		UserEntity user = repo.findByEmailAndPassword(email,password);
		
		if(user == null) {
			model.addAttribute("msg","Invalid Email/Password");
			return "login";
		}
		
	    return "homepage";
	}
	
	
}
