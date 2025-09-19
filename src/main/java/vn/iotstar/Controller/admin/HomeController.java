package vn.iotstar.Controller.admin;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @GetMapping("/")
    public String home() {
        return "redirect:/admin/categories";
    }

    @GetMapping("/admin")
    public String admin() {
        return "redirect:/admin/categories";
    }
}
