package webe.example.VegeApp.Controller;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/product")
public class ProductController {

    @GetMapping("/all")
    public String getProduct(){
        return "welcome";
    }


    @GetMapping("/del")
    @PreAuthorize("hasAuthority('ROLE_ADMIN')")
    public String user(){
        return "admin....";
    }


    @GetMapping("/select")
    @PreAuthorize("hasAuthority('ROLE_USER')")
    public String chooseProduct(){
        return "apple, banana, orages";
    }

    @GetMapping("/profile")
    @PreAuthorize("hasAuthority('ROLE_ADMIN') or hasAuthority('ROLE_USER')")
    public String profileProduct(){
        return "Manjay";
    }
}
