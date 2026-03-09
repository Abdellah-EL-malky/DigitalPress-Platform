package com.digitalpress.comment.service;

import com.digitalpress.comment.entity.Comment;
import com.digitalpress.comment.repository.CommentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CommentService {

    private final CommentRepository commentRepository;

    public Comment add(Comment comment) {
        comment.setStatus(Comment.Status.APPROVED);
        return commentRepository.save(comment);
    }

    public List<Comment> getByArticle(Long articleId) {
        return commentRepository.findByArticleId(articleId);
    }

    public Comment moderate(Long id, String status) {
        Comment comment = commentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Comment not found"));
        comment.setStatus(Comment.Status.valueOf(status));
        return commentRepository.save(comment);
    }

    public void delete(Long id) {
        commentRepository.deleteById(id);
    }
}
