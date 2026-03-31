package rowd.lab4.springboot;

import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(path = "/UserApi", produces = "application/json")
@CrossOrigin(origins = "*")
public class MyController {

    User myUser;

    public MyController()
    {
        myUser = new User();
        myUser.setFirstName("Piotr");
        myUser.setLastName("Bilski");
    }

    @GetMapping("/UserInfo")
    public User get()
    {
        return myUser;
    }

    @PostMapping
    public ResponseEntity<User> post(@RequestBody User myUser)
    {
        HttpHeaders headers = new HttpHeaders();
        return new ResponseEntity<>(myUser, headers, HttpStatus.CREATED);
    }
}
