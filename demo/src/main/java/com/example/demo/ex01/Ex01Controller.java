package com.example.demo.ex01;

import com.example.demo.ex01.model.Ex01Dto;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequestMapping("/ex01")
@RestController
@RequiredArgsConstructor
public class Ex01Controller {
    private final Ex01Service ex01Service;

    @PostMapping("/req")
    public ResponseEntity save(@RequestBody Ex01Dto.Req dto) {
        ex01Service.save(dto);
        return ResponseEntity.ok("success");
    }
}
