package com.example.menuservice.reposotories;

import com.example.menuservice.entity.Menu;
import com.example.menuservice.entity.MenuStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface MenuRepository extends JpaRepository<Menu, Long> {

    List<Menu> findByMenuDateAndStatus(LocalDate menuDate, MenuStatus status);

    boolean existsByMenuDateAndStatus(LocalDate menuDate, MenuStatus status);
}
