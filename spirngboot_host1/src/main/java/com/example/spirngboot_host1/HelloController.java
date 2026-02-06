package com.example.spirngboot_host1;


import org.springframework.web.bind.annotation.*;

@RestController
public class HelloController {

    @GetMapping("/hello")
    public HelloResponse hello(){
        return new HelloResponse("Hello World!");
    }

    @PostMapping("/hello")
    public HelloResponse set(@RequestBody String name){
        return new HelloResponse("hello " + name);
    }

    @GetMapping("/hello/{name}")
    public HelloResponse hello(@PathVariable String name){
        return new HelloResponse("Hello World!" +name);
    }


}
