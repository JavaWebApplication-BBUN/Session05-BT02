package com.restaurant.bai2.controller;

import com.restaurant.bai2.model.Dish;
import com.restaurant.bai2.service.DishService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.ArrayList;
import java.util.List;

@Controller
public class DishController {

    private final DishService dishService;

    public DishController(DishService dishService) {
        this.dishService = dishService;
    }

    @GetMapping(value = "/dishes")
    public String showDish (Model model) {

        List<Dish> dishList = dishService.getAllDishes();

        model.addAttribute("dishes", dishList);

        return "dish-list";
    }
}
