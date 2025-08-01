package in.sp.main.Client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "UserService")
public interface UserClient {
    @GetMapping("/users/{id}")
   public UserDto getUserById(@PathVariable("id") Long id);
}