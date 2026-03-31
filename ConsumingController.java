package rowd.lab4.springboot;


import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.ui.Model;
import org.springframework.http.ResponseEntity;

@Controller
@RequestMapping("/UserApi")
public class ConsumingController {

    @GetMapping public String get(Model model)
    {
        RESTProvider restTemplate = new RESTProvider();

        model.addAttribute("user", restTemplate.getUserData());
        model.addAttribute("model", new User());
        return "userinfo";
    }

    @PostMapping
    public String post(@ModelAttribute("model") User user, Model model)
    {

        RESTProvider restTemplate = new RESTProvider();

        ResponseEntity<User> response = restTemplate.post(user);

        model.addAttribute("user", response.getBody());
        model.addAttribute("headers",
                response.getHeaders() + " " + response.getStatusCode());
        return "userinfo";
    }
}
