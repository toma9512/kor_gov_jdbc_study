package com.korit.study1.entity;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Builder
public class Todo {
    private Integer todoId;
    private String content;
    private String username;
    private LocalDateTime createDt;
    private LocalDateTime updateDt;
}
