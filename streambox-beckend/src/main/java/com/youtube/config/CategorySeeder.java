package com.youtube.config;

import com.youtube.entity.CategoryEntity;
import com.youtube.repository.CategoryRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Server ishga tushganda "category" jadvali bo'sh bo'lsa,
 * standart kategoriyalarni avtomatik qo'shib qo'yadi.
 * Shu tufayli "Video yuklash" sahifasidagi Kategoriya dropdown bo'sh chiqmaydi.
 */
@Component
public class CategorySeeder implements CommandLineRunner {

    private final CategoryRepository categoryRepository;

    public CategorySeeder(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    @Override
    public void run(String... args) {
        if (categoryRepository.count() > 0) {
            return; // kategoriyalar allaqachon mavjud, hech narsa qilmaymiz
        }

        List<String> defaultNames = List.of(
                "Ta'lim",
                "Musiqa",
                "O'yinlar",
                "Sport",
                "Kino va animatsiya",
                "Yangiliklar",
                "Texnologiya",
                "Sayohat",
                "Kulgili",
                "Boshqa"
        );

        for (String name : defaultNames) {
            CategoryEntity entity = new CategoryEntity();
            entity.setName(name);
            entity.setCreatedDate(LocalDateTime.now());
            categoryRepository.save(entity);
        }
    }
}