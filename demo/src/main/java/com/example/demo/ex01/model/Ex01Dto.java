package com.example.demo.ex01.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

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


    @Getter
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class Res {
        private Long idx;
        private String title;
        private String contents;

        public static Res from(Ex01 entity) {
            return Res.builder()
                    .idx(entity.getIdx())
                    .title(entity.getTitle())
                    .contents(entity.getContents())
                    .build();
        }
    }
}
