package com.example.demo.ex01;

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

}
