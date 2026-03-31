package rowd.lab4.springboot;

import org.springframework.http.ResponseEntity;
import org.springframework.web.client.RestTemplate;

public class RESTProvider {
    RestTemplate rest = new RestTemplate();

    public User getUserData()
    {
        return rest.getForObject(
                "http://localhost:8080/UserApi/UserInfo",
                User.class);
    }

    public ResponseEntity<User> post(User user)
    {
        return rest.postForEntity(
                "http://localhost:8080/UserApi", user, User.class, "");
    }
}
