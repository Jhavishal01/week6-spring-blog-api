package com.blogapi.model.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CommentDto {
    private Long id;

    @NotBlank(message = "Content is required")
    @Size(max = 500, message = "Comment must not exceed 500 characters")
    private String content;

    @NotBlank(message = "Author is required")
    private String author;

    private Long postId;
    private LocalDateTime createdAt;
}
