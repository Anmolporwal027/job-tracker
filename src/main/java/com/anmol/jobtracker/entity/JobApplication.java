package com.anmol.jobtracker.entity;

import java.time.LocalDate;
import java.time.LocalDateTime;

import com.anmol.jobtracker.enums.ApplicationStatus;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name="job_application")
@Data
public class JobApplication {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private long id;
	
	@Column(nullable=false)
	private String companyName;
	
	@Column(nullable=false)
	private String jobRole;
	
	@Column(nullable=false)
	private LocalDate appliedDate;
	
	@Column(nullable=false)
	private LocalDate interviewDate;
	
	@Enumerated(EnumType.STRING)
	@Column(nullable=false)
	private ApplicationStatus status;
	
	private String notes;
	
	@Column(nullable=false)
	private LocalDateTime createdAt;
	
	@Column(nullable=false)
	private LocalDateTime updatedAt;
	
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name="user_id",nullable=false)
	private User user; 
	
	@PrePersist
	public void prePersist() {
		this.createdAt = LocalDateTime.now();
		this.updatedAt = LocalDateTime.now();
	}
	
	@PreUpdate 
	public void preUpdate() {
		this.updatedAt = LocalDateTime.now();
	}
	
	
}
