package com.example.debasmita.controller;
@RestController
@RequestMapping("/api/v1")
public class TestController {

    @GetMapping("/test")
    public ResposeEntity<String> test() {
        return ResponseEntity.ok().body("This Test Success..");
    }
}
