package com.klef.fsad.exam;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import java.util.Date;

@SpringBootApplication
public class Application {

public static void main(String[] args) {
SpringApplication.run(Application.class, args);
}

@Bean
CommandLineRunner run(CourseRepository repo) {
return args -> {
repo.save(new Course("Java","Core Java",new Date(),"Active"));
repo.save(new Course("Python","Basics",new Date(),"Active"));
repo.save(new Course("Spring","Spring Boot",new Date(),"Active"));
};
}
}