package com.example.meuControle.controllers;

import com.example.meuControle.domains.User;
import com.example.meuControle.services.HelloWorldService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@RestController
@RequestMapping("/hello-world")
public class HelloWorldController {

  private HelloWorldService helloWorldService;

  public HelloWorldController(HelloWorldService helloWorldService) {
    this.helloWorldService = helloWorldService;
  }

  @GetMapping
  public String hello() {
    return helloWorldService.getHelloMessage();
  }

  @PostMapping("/{id}")
  public String postMethodName(@PathVariable("id") String id, @RequestBody User body) {

    return "HelloWord" + " - " + body.getName() + " - " + body.getEmail() + " - " + id;
  }

}
