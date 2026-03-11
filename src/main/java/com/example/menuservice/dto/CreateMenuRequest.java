package com.example.menuservice.dto;

import lombok.Data;

import java.time.LocalTime;

@Data
public class CreateMenuRequest {

    private String title;
    private String description;
    private Double price;

    private LocalTime startTime; // ex 08:00
    private LocalTime endTime;   // ex 23:59
}