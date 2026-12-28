package com.example.demo;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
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
public class User {
	@Id
	@Column(updatable = false)
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id ;
	
	@Column(updatable = false)
	@CreationTimestamp
	private LocalDateTime createdOn;
	
	@UpdateTimestamp
	private LocalDateTime lastUpdated ;
	
	@NonNull
	@NotBlank(message = "First Name is required")
	@Column(length = 100,nullable = false)
	private String firstName;
	
	@NonNull
	@NotBlank(message = "Last Name is required")
	@Column(length = 100,nullable = false)
	private String lastName;
	
	@NonNull
	@NotBlank(message = "Email is required")
	@Email(message = "Invalid email address")
	@Column(unique = true,length = 100,nullable = false)
	private String email;
	
	@NonNull
	@NotBlank(message = "Phone Number is required")
	@Pattern(regexp = "^\\+?[1-9]\\d{7,14}$",
	message = "Invalid phone number")
	@Column(unique = true,length = 16,nullable = false)
	private String phone;
	
	@NonNull
	@NotBlank(message = "Password is required")
	@Column(length = 255,nullable = false)
	private String password;
	
	@NonNull
	@Column(nullable = false)
	@Enumerated(EnumType.STRING)
	private AccountRole accountRole;

	@NonNull
	@Column(nullable = false)
	@Enumerated(EnumType.STRING)
	private AccountStatus status;	
	
//	@NotNull(message = "Latitude is required") // since user decide to not share location
	@DecimalMin(value = "-90.0",message = "Latitude must be >= -90")
	@DecimalMax(value = "90.0",message = "Latitude must be <= 90")
	@Column(precision = 9, scale = 7)
    @Digits(integer = 2, fraction = 7)
	private BigDecimal latitude ;
	
//	@NotNull(message = "Longitude is required") // since user decide to not share location
	@DecimalMin(value = "-180.0",message = "Longitude must be >= -180")
	@DecimalMax(value = "180.0",message = "Longitude must be <= 180")
	@Column(precision = 10, scale = 7)
	@Digits(integer = 3, fraction = 7)
	private BigDecimal longitude;

}
