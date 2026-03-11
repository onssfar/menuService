package com.example.menuservice.dto;

import lombok.Data;

import java.time.LocalTime;

@Data
public class UpdateMenuRequest {

    private String title;
    private String description;
    private Double price;

    private LocalTime startTime;
    private LocalTime endTime;
}