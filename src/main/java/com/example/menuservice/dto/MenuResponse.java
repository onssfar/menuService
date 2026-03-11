package com.example.menuservice.dto;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalTime;

@Data
@Builder
public class MenuResponse {

    private Long idMenuResponse;
    private String title;
    private String description;
    private Double price;
    private String status;

    private LocalDate menuDate;
    private LocalTime startTime;
    private LocalTime endTime;

    private boolean active;
}