package com.klef.fsad.exam;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.Date;
@RestController
public class CourseController {
@Autowired
private CourseRepository repo;
@PostMapping("/insert")
public Course insert(@RequestParam String name,@RequestParam String description,@RequestParam String status){
Course c=new Course(name,description,new Date(),status);
return repo.save(c);
}
@GetMapping("/get/{id}")
public Course get(@PathVariable int id){
return repo.findById(id).orElse(null);
}
}
