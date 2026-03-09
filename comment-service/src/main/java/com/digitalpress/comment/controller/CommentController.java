package com.digitalpress.comment.controller;

import com.digitalpress.comment.entity.Comment;
import com.digitalpress.comment.service.CommentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/comments")
@RequiredArgsConstructor
public class CommentController {

    private final CommentService commentService;

    @PostMapping
    public ResponseEntity<Comment> add(@RequestBody Comment comment) {
        return ResponseEntity.ok(commentService.add(comment));
    }

    @GetMapping("/article/{articleId}")
    public ResponseEntity<List<Comment>> getByArticle(@PathVariable Long articleId) {
        return ResponseEntity.ok(commentService.getByArticle(articleId));
    }

    @PatchMapping("/{id}/moderate")
    public ResponseEntity<Comment> moderate(@PathVariable Long id, @RequestParam String status) {
        return ResponseEntity.ok(commentService.moderate(id, status));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        commentService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
