package com.example.menuservice.service;


import com.example.menuservice.dto.CreateMenuRequest;
import com.example.menuservice.dto.MenuResponse;
import com.example.menuservice.dto.UpdateMenuRequest;
import com.example.menuservice.entity.Menu;
import com.example.menuservice.entity.MenuStatus;
import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class MenuService {

    private final com.example.menuservice.reposotories.MenuRepository menuRepository;

    public MenuResponse createMenu(CreateMenuRequest request) {

        LocalDate today = LocalDate.now();

        Menu menu = Menu.builder()
                .title(request.getTitle())
                .description(request.getDescription())
                .price(request.getPrice())
                .menuDate(today)
                .startTime(request.getStartTime())
                .endTime(request.getEndTime())
                .status(MenuStatus.ACTIVE)
                .createdAt(LocalDateTime.now())
                .updatedAt(LocalDateTime.now())
                .build();

        menuRepository.save(menu);

        return mapToResponse(menu);
    }

    //  Récupérer menu du jour
    public List<MenuResponse> getTodayMenu() {

        List<Menu> menus = menuRepository.findByMenuDateAndStatus(
                LocalDate.now(),
                MenuStatus.ACTIVE
        );

        return menus.stream()
                .map(this::mapToResponse)
                .toList();
    }

    public MenuResponse getMenuById(Long id) {

        Menu menu = menuRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Menu not found"));

        return mapToResponse(menu);
    }

    // Modifier menu
    public MenuResponse updateMenu(Long id, UpdateMenuRequest request) {

        Menu menu = menuRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Menu introuvable"));

        menu.setTitle(request.getTitle());
        menu.setDescription(request.getDescription());
        menu.setPrice(request.getPrice());
        menu.setStartTime(request.getStartTime());
        menu.setEndTime(request.getEndTime());
        menu.setUpdatedAt(LocalDateTime.now());

        menuRepository.save(menu);

        return mapToResponse(menu);
    }

    // 🔹 Expiration automatique à minuit
    @Scheduled(cron = "0 0 0 * * ?")
    public void expireMenus() {
        List<Menu> menus = menuRepository
                .findByMenuDateAndStatus(LocalDate.now(), MenuStatus.ACTIVE);

        for (Menu menu : menus) {
            menu.setStatus(MenuStatus.EXPIRED);
            menuRepository.save(menu);
        }
    }

    private MenuResponse mapToResponse(Menu menu) {
        return MenuResponse.builder()
                .idMenuResponse(menu.getIdMenu())
                .title(menu.getTitle())
                .description(menu.getDescription())
                .price(menu.getPrice())
                .status(menu.getStatus().name())
                .menuDate(menu.getMenuDate())
                .startTime(menu.getStartTime())
                .endTime(menu.getEndTime())
                .active(menu.isActive())
                .build();
    }

    public void deleteMenu(Long id) {

        Menu menu = menuRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Menu not found"));

        menuRepository.delete(menu);
    }
}