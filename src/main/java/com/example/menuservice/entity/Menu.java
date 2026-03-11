package com.example.menuservice.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Entity
@Table(name = "menus")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Menu {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idMenu;

    private String title;

    @Column(length = 1000)
    private String description;

    private Double price;

    @Enumerated(EnumType.STRING)
    private MenuStatus status;

    private LocalDate menuDate; // date du menu (ex: 2026-02-25)

    private LocalTime startTime; // 08:00

    private LocalTime endTime;   // 23:59

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

    public boolean isActive() {
        LocalTime now = LocalTime.now();
        return status == MenuStatus.ACTIVE &&
                now.isAfter(startTime) &&
                now.isBefore(endTime);
    }
}
