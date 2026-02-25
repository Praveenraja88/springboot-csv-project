package com.kce.practicecsv.repository;

import org.springframework.stereotype.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import com.kce.practicecsv.model.*;

@Repository
public interface StudentRepository extends JpaRepository<Student,Long> {
	
	List<Student> findByDept(String dept);
}
