package com.rahulscripts.LearningsRESTAPIs.service.impl;

import com.rahulscripts.LearningsRESTAPIs.config.MapperConfig;
import com.rahulscripts.LearningsRESTAPIs.dto.AddStudentRequestDto;
import com.rahulscripts.LearningsRESTAPIs.dto.StudentDto;
import com.rahulscripts.LearningsRESTAPIs.entity.Student;
import com.rahulscripts.LearningsRESTAPIs.repository.StudentRepository;
import com.rahulscripts.LearningsRESTAPIs.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class StudentServiceImpl implements StudentService {

    private final StudentRepository studentRepository;
    private final ModelMapper modelMapper;

    @Override
    public List<StudentDto> getAllStudents() {
        List<Student> students = studentRepository.findAll();
        return students
                .stream()
                .map(student -> new StudentDto(student.getId(),student.getName(),student.getEmail()))
                .toList();
    }

    @Override
    public StudentDto getStudentById(Long id){
        Student student = studentRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("User id not fount by this id:"+id));
        return modelMapper.map(student, StudentDto.class);
    }

    @Override
    public StudentDto createNewStudent(AddStudentRequestDto addStudentRequestDto) {
        Student newStudent = modelMapper.map(addStudentRequestDto,Student.class);
        Student student = studentRepository.save(newStudent);
        return modelMapper.map(student, StudentDto.class);
    }

    @Override
    public void deleteStudentById(Long id) {
        if(!studentRepository.existsById(id)){
            throw new IllegalArgumentException("No User exist with this id: "+id);
        }else{
            studentRepository.deleteById(id);
        }
    }

    @Override
    public StudentDto updateStudent(Long id, AddStudentRequestDto addStudentRequestDto) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Student Not Exist With this id: "+id));
        modelMapper.map(addStudentRequestDto,student);
        student = studentRepository.save(student);
        return modelMapper.map(student, StudentDto.class);
    }

    @Override
    public StudentDto updatePartialStudent(Long id, Map<String, Object> updates) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Student Not Exist With this id: "+id));
        updates.forEach((field,value) -> {
            switch (field){
                case "name":
                    student.setName((String) value);
                break;
                case "email":
                    student.setEmail((String) value);
                break;
                default:
                    throw new IllegalArgumentException("field is not supported");
            }
        });
        Student savedStudent = studentRepository.save(student);
        return  modelMapper.map(savedStudent, StudentDto.class);
    }
}
