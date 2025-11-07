package com.example.bookmark.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Table;
import org.springframework.data.annotation.Id;

public class Bookmark {

    @Entity
    @Table(name = "Bookmark_menu")
    public class BookmarkMenu {

        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;

        private Long userId;

        private Long menuId;

        private String temperature;
        private String size;
        private String memo;
    }

}
