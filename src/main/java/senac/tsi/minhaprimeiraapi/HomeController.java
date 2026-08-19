package senac.tsi.minhaprimeiraapi;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;

@RestController("/home")
public class HomeController {

    @GetMapping
    public String Hello() {
        return "Hello World";
    }

    @GetMapping("/now")
    public LocalDateTime Now() {
        return LocalDateTime.now();
    }

}


