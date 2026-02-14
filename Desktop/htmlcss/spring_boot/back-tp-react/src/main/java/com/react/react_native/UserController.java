package com.react.react_native;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/adduser")
    public ResponseEntity<User> addUser(@RequestBody User user) {
        return new ResponseEntity<>(this.userService.addUser(user), HttpStatus.CREATED) ;

    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody User user){
        try {
            User userConnected = this.userService.getUser(user.getEmail(), user.getPassword());
            //return new ResponseEntity<>(this.userService.getUser(user.getEmail(), user.getPassword()), HttpStatus.OK);
            return ResponseEntity.ok(userConnected);

        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(e.getMessage());
        }

    }
    @PutMapping("/update")
    public ResponseEntity<User> updatePassword(@RequestBody User user){
        return ResponseEntity.ok(this.userService.updatePassword(user));

    }

    @PutMapping("/update/profil/{id}")
    public ResponseEntity<User> updateUser(@PathVariable Long id,@RequestBody User user){

            return new ResponseEntity<>(this.userService.updateUser(id,user), HttpStatus.OK);

    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> deleteUser(@PathVariable Long id){
        this.userService.deleteUser(id);
        return ResponseEntity.ok().build();


    }
}


