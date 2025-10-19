package com.sky.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.sky.dto.DishDTO;
import com.sky.entity.Dish;
import org.springframework.stereotype.Service;


public interface DishService extends IService<Dish> {

    /**
     * 新增菜品和对应口味
     * @param dishDTO
     */
   public void saveWithFlavor(DishDTO dishDTO);
}
