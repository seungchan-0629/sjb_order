package com.example.demo.ex01;

import com.example.demo.ex01.model.Ex01;
import com.example.demo.ex01.model.Ex01Dto;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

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

    public List<Ex01Dto.Res> list() {
        List<Ex01> ex01List = ex01Repository.findAll();
        return ex01List.stream().map(Ex01Dto.Res::from).toList();
    }
}
