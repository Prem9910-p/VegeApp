package webe.example.VegeApp.Controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import webe.example.VegeApp.Dto.LoginRequest;
import webe.example.VegeApp.Dto.RegisterRequest;
import webe.example.VegeApp.Entity.User;
import webe.example.VegeApp.Repository.UserRepository;

import java.util.Optional;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private AuthenticationManager authenticationManager;

    @PostMapping("/register")
    public String register(@RequestBody RegisterRequest registerRequest){

       Optional<User> user=userRepository.findUserByEmail(registerRequest.getEmail());
//               .orElseThrow(()->new UsernameNotFoundException("user not found"));
        if(user.isPresent()){
            return "user already present";
        }
        User user1=new User();
        user1.setEmail(registerRequest.getEmail());
        user1.setPassword(passwordEncoder.encode(registerRequest.getPassword()));
        user1.setName(registerRequest.getName());
        user1.setRole("USER");
        userRepository.save(user1);
        return ("Registration successful");

    }

    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody LoginRequest loginRequest){

       Authentication authentication= authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        loginRequest.getEmail(),
                        loginRequest.getPassword()

                )
        );

       if(authentication.isAuthenticated()){
           return ResponseEntity.status(HttpStatus.CREATED).body("login successfull");
       }

       return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("login failed");
    }
}
