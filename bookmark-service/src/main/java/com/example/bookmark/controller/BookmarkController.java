package com.example.bookmark.controller;

import com.example.bookmark.model.Bookmark;
import com.example.bookmark.repository.BookmarkRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users/{userId}/bookmarks")
@RequiredArgsConstructor
public class BookmarkController {

    private final BookmarkRepository bookmarkRepository;
    // private final CartClient cartClient; // 장바구니 서비스 생기면 주입


    @GetMapping
    public ResponseEntity<List<Bookmark>> getMyBookmarks(@PathVariable Long userId) {
        List<Bookmark> list = bookmarkRepository.findByUserId(userId);
        return ResponseEntity.ok(list);
    }


    @PostMapping
    public ResponseEntity<Bookmark> createBookmark(@PathVariable Long userId,
                                                   @RequestBody Bookmark request) {
        if (request.getMenuId() != null &&
                bookmarkRepository.existsByUserIdAndMenuId(userId, request.getMenuId())) {
            return ResponseEntity.badRequest().build();
        }

        request.setUserId(userId); // URL에서 받은 사용자 고정
        Bookmark saved = bookmarkRepository.save(request);
        return ResponseEntity.ok(saved);
    }


    @DeleteMapping("/{bookmarkId}")
    public ResponseEntity<Void> deleteBookmark(@PathVariable Long userId,
                                               @PathVariable Long bookmarkId) {
        if (!bookmarkRepository.existsById(bookmarkId)) {
            return ResponseEntity.notFound().build();
        }
        bookmarkRepository.deleteById(bookmarkId);
        return ResponseEntity.ok().build();
    }


    @PostMapping("/{bookmarkId}/to-cart")
    public ResponseEntity<Void> bookmarkToCart(@PathVariable Long userId,
                                               @PathVariable Long bookmarkId) {
        Bookmark bm = bookmarkRepository.findById(bookmarkId)
                .orElse(null);
        if (bm == null) {
            return ResponseEntity.notFound().build();
        }

        // cartClient.addToCart(userId, bm.getMenuId(), bm.getSize(), bm.getTemperature(), bm.getMemo());

        return ResponseEntity.ok().build();
    }
}
