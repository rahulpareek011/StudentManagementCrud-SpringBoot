package com.rahulscripts.LearningsRESTAPIs.repository;

import com.rahulscripts.LearningsRESTAPIs.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StudentRepository extends JpaRepository<Student,Long> {


}
