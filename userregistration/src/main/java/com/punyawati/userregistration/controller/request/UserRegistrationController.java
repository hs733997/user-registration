package com.punyawati.userregistration.controller.request;

import com.punyawati.userregistration.entity.RegisteredUserDetails;
import com.punyawati.userregistration.repository.RegistrationRepository;
import com.punyawati.userregistration.service.UserService;
import jakarta.persistence.EntityManager;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/v1/users")
public class UserRegistrationController {
    @Autowired
    private UserService userService;
    @GetMapping("/{userId}")
    private ResponseEntity<RegisteredUserDetails> getUserById(@PathVariable Integer userId){
        RegisteredUserDetails userDetails = userService.getUserById(userId);
        return ResponseEntity.ok(userDetails);
    }
    @PostMapping("/save")
    private ResponseEntity<RegisteredUserDetails> saveUser(@RequestBody RegisteredUserDetails userDetails){
        userService.save(userDetails);
        return ResponseEntity.ok(userDetails);
    }
    @PostMapping("/saveall")
    private ResponseEntity<List<RegisteredUserDetails>> saveUsers(@RequestBody List<RegisteredUserDetails> userDetails){
        userService.saveAll(userDetails);
        return ResponseEntity.ok(userDetails);
    }
    @DeleteMapping("deleteAll")
    private ResponseEntity<String> deleteAll(){
        userService.deleteAll();
        return ResponseEntity.ok("Deleted Successfully");
    }
}
