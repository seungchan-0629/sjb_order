package com.example.demo.ex01.model;

import lombok.Getter;

public class Ex01Dto {
    
    @Getter
    public static class Req {
        public Object toEntity;
        private String title;
        private String contents;
        
        public Ex01 toEntity() {
            return Ex01.builder()
                    .title(this.title)
                    .contents(this.contents)
                    .build();
        }
    }
}
