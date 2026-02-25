package com.example.demo.ex01;

import com.example.demo.ex01.model.Ex01Dto;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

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

    @GetMapping("/read/{idx}")
    public ResponseEntity read(@PathVariable Long idx) {
        Ex01Dto.Res dto = ex01Service.read(idx);
        return ResponseEntity.ok(dto);
    }

    @GetMapping("/list")
    public ResponseEntity list() {
        List<Ex01Dto.Res> dto = ex01Service.list();
        return ResponseEntity.ok(dto);
    }
}
