package com.anmol.jobtracker.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.anmol.jobtracker.entity.JobApplication;

public interface JobApplicationRepository extends JpaRepository<JobApplication, Long>{

}
