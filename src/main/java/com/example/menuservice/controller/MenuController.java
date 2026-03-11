package com.example.menuservice.controller;

import com.example.menuservice.dto.CreateMenuRequest;
import com.example.menuservice.dto.MenuResponse;
import com.example.menuservice.dto.UpdateMenuRequest;
import com.example.menuservice.service.MenuService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class MenuController {

    private final MenuService menuService;

    @PostMapping("/menus")
    public ResponseEntity<MenuResponse> createMenu(
            @RequestBody CreateMenuRequest request
    ) {

        return ResponseEntity.ok(menuService.createMenu(request));
    }

    @GetMapping("/todayMenu")
    public ResponseEntity<List<MenuResponse>> getTodayMenu() {

        return ResponseEntity.ok(menuService.getTodayMenu());
    }

    @GetMapping("/menus/{id}")
    public ResponseEntity<MenuResponse> getMenuById(@PathVariable Long id) {

        return ResponseEntity.ok(menuService.getMenuById(id));
    }

    @PutMapping("/menus/{id}")
    public ResponseEntity<MenuResponse> updateMenu(
            @PathVariable Long id,
            @RequestBody UpdateMenuRequest request
    ) {

        return ResponseEntity.ok(menuService.updateMenu(id, request));
    }

    @DeleteMapping("/menus/{id}")
    public ResponseEntity<Void> deleteMenu(@PathVariable Long id) {

        menuService.deleteMenu(id);

        return ResponseEntity.noContent().build();
    }
}