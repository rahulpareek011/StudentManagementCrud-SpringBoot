package com.rahulscripts.LearningsRESTAPIs.service;

import com.rahulscripts.LearningsRESTAPIs.dto.AddStudentRequestDto;
import com.rahulscripts.LearningsRESTAPIs.dto.StudentDto;
import com.rahulscripts.LearningsRESTAPIs.entity.Student;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;
import java.util.Map;

public interface StudentService {
    List<StudentDto> getAllStudents();

    StudentDto getStudentById(Long id);

    StudentDto createNewStudent(AddStudentRequestDto addStudentRequestDto);

    void deleteStudentById(Long id);

    StudentDto updateStudent(Long id,AddStudentRequestDto addStudentRequestDto);

    StudentDto updatePartialStudent(Long id, Map<String,Object> updates);
}
