package config;



import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
@Configuration
@ComponentScan(basePackages = {
        "config",
        "dao",
        "service",
        "Controller"
})
public class AppConfig {

}