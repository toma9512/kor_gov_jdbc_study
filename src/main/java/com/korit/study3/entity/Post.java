package com.korit.study3.entity;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Builder
public class Post {
    private Integer id;
    private String title;
    private String content;
    private String username;
    private LocalDateTime createDt;
}
