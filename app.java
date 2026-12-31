
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
@RestController
public class HappyNewYearApplication {

    @GetMapping("/")
    public String home() {
        return "Happy new year";
    }

    public static void main(String[] args) {
        SpringApplication.run(HappyNewYearApplication.class, args);
    }
}
