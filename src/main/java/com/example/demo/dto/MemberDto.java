package com.example.demo.dto;

import lombok.Builder;
import lombok.Data;

import java.sql.Date;

@Data
@Builder
public class MemberDto {
    private Long id;
    private String name;
    private String email;
    private String title;
    private String description;
    private Date created;
    private Date updated;
}
