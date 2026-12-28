package com.example.demo;

import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@RequiredArgsConstructor
@Getter
@Setter
@Entity
public class Category {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long categoryId;
	
	@NonNull
	@NotBlank(message = "Category name is required")
	@Column(unique = true,length = 100, nullable = false)
	private String categoryName ;
	
	@NonNull
	@NotBlank(message = "Category Description is required")
	@Column(length = 300 , nullable = false)
	private String categoryDescription;
	
	@Column(nullable = false)
	private boolean isActive = true ;
	
	@CreationTimestamp
	@Column(updatable = false)
	private LocalDateTime createdAt;
}
