package com.example.demo.ex01;

import com.example.demo.ex01.model.Ex01;
import com.example.demo.ex01.model.Ex01Dto;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class Ex01Service {
    private final Ex01Repository ex01Repository;

    public void save(Ex01Dto.Req dto) {
        ex01Repository.save(dto.toEntity());
    }

    public Ex01Dto.Res read(Long idx) {
        Ex01 ex01 = ex01Repository.findById(idx).orElseThrow(
                () -> new RuntimeException());
        return Ex01Dto.Res.from(ex01);
    }
}
