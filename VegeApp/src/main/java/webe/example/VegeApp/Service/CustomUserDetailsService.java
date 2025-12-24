package webe.example.VegeApp.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import webe.example.VegeApp.Entity.User;
import webe.example.VegeApp.Repository.UserRepository;


@Service
public class CustomUserDetailsService implements UserDetailsService{

    @Autowired
   private UserRepository userRepository;


    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        User user=userRepository.findUserByEmail(email)
                .orElseThrow(()->new UsernameNotFoundException("not found user"+email));


        return org.springframework.security.core.userdetails.User
                .withUsername(user.getEmail())
                .password(user.getPassword())
                .roles(user.getRole())
                .build();

    }
}

