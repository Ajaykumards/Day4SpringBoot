package com.example.Day4Springboot;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users")
public class UserController
{
    @GetMapping("/{id}")
    public ResponseEntity<String> getUserId(@PathVariable int id)
    {
        return ResponseEntity.ok("Requested user with id: "+id);
    }

    @GetMapping("/search")
    public ResponseEntity<String> serachuser(@RequestParam String name)
    {
        return ResponseEntity.ok("Searching user with name: "+name);
    }

    @PostMapping
    public ResponseEntity<User> createuser(@RequestBody User user)
    {
        user.setId(1);
        return ResponseEntity.ok(user);
    }

    @PutMapping("/{id}")
    public ResponseEntity<String> updateuser(@PathVariable int id,@RequestBody User user)
    {
        return ResponseEntity.ok("Updated user "+id+" with name "+user.getName());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteuser(@PathVariable int id)
    {
        return ResponseEntity.ok("Deleted user with ID"+id);
    }
}
